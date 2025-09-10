package com.realtime.v1.statistics;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.DoubleAdder;
import java.util.concurrent.atomic.LongAdder;

import com.realtime.statistics.Statistics;
import com.realtime.statistics.StatisticsView;

public class StatisticsImpl implements Statistics {
    private int min;
    private int max;
    private BigInteger sum;
    private BigInteger count;
    private BigInteger sumOfSquares;


    public StatisticsImpl() {
        this.min = Integer.MAX_VALUE;
        this.max = Integer.MIN_VALUE;
        this.sum = BigInteger.ZERO;
        this.count = BigInteger.ZERO;
        this.sumOfSquares = BigInteger.ZERO;
    }

    @Override
    public synchronized void event(int n) {
        int local_min;
        int local_max;
        String sumString;
        String countString;
        String sumOfSquaresString;
        BigInteger bigN = BigInteger.valueOf(n);
        BigInteger squareBig = bigN.multiply(bigN);

        synchronized (this) {
            if (n < min) {
                min = n;
            }
            if (n > max) {
                max = n;
            }

            sum = sum.add(bigN);
            count = count.add(BigInteger.ONE);
            sumOfSquares = sumOfSquares.add(squareBig);
            

            local_min = min;
            local_max = max;
            sumString = sum.toString();
            countString = count.toString();
            sumOfSquaresString = sumOfSquares.toString();
        }

        StatisticsView.getInstance().publish(local_min, local_max, countString, sumString, sumOfSquaresString);
    }
}