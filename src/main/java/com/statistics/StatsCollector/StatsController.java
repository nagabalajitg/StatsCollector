package com.statistics.StatsCollector;

import org.springframework.web.bind.annotation.RestController;

import com.realtime.statistics.Statistics;
import com.realtime.statistics.StatisticsView;
import com.realtime.v1.statistics.StatisticsImpl;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class StatsController {
	private static Statistics stats = null;
	private static ExecutorService executor = null;

	@GetMapping("/ingest")
	public String ingest(@RequestParam("threads") int threads) {
		String result = "Ingestion in already progress";
		if (threads <= 0) {
			return "Number of threads should be greater than 0";
		}
		if (executor == null || executor.isShutdown()) {
			synchronized (this) {
				if (executor == null || executor.isShutdown()) {
					stats = new StatisticsImpl();
					executor = Executors.newFixedThreadPool(threads);
					executor.submit(() -> {
						while (true) {
							stats.event(ThreadLocalRandom.current().nextInt(0, 5));
						}
					});
					result = "Ingestion started with " + threads + " threads";
				}
			}
		}
		return result;
	}

	@GetMapping("/stopIngestion")
	public String stopIngestion() {
		String result = "No ingestion in progress";
		if (executor != null && !executor.isShutdown()) {
			synchronized (this) {
				if (executor != null && !executor.isShutdown()) {
					executor.shutdownNow();
					stats = null;
					StatisticsView.getInstance().reset();
					result = "Ingestion stopped";
				}
			}
		}
		return result;
	}


	@GetMapping("/stats")
	public String stats() {
		if (stats == null) {
			return "No stats available.";
		}
		StatisticsView view = StatisticsView.getInstance();
		if (stats == null) {
			return "No stats available.";
		}
		return "Min: " + view.min() + 
		", Max: " + view.max() + 
		", Mean: " + view.mean() + 
		", Variance: " + view.variance();
	}

}
