# StatsCollector

StatsCollector is a Java Spring Boot project that exposes REST API endpoints for collecting and analyzing real-time statistics from ingested integer events.

## Code Flow

The main logic resides in [`StatsController`](src/main/java/com/statistics/StatsCollector/StatsController.java), which provides three REST API endpoints:

### Endpoints

1. **Start Ingestion**
   - **URL:** `/ingest?threads={number}`
   - **Method:** GET
   - **Description:** Starts ingesting random integer events using the specified number of threads. Each thread generates random numbers and feeds them to the statistics collector.

2. **Stop Ingestion**
   - **URL:** `/stopIngestion`
   - **Method:** GET
   - **Description:** Stops the ingestion process and resets the statistics.

3. **Get Statistics**
   - **URL:** `/stats`
   - **Method:** GET
   - **Description:** Returns the current statistics, including minimum, maximum, mean, and variance of the ingested events.

## How It Works

- When ingestion is started, multiple threads generate random integers and submit them to the statistics collector.
- The statistics collector maintains running statistics (min, max, mean, variance) in a thread-safe manner.
- You can stop ingestion at any time, which halts all threads and resets the statistics.
- The `/stats` endpoint provides a snapshot of the current statistics.

## Example Usage

Start ingestion with 4 threads:

GET http://localhost:8080/ingest?threads=4

Stop ingestion:

GET http://localhost:8080/stopIngestion

Get current statistics:

GET http://localhost:8080/stats

## Files

- `src/main/java/com/statistics/StatsCollector/StatsController.java` - Main REST controller
- `src/main/java/com/realtime/statistics/Statistics.java` - Statistics interface
- `src/main/java/com/realtime/v1/statistics/StatisticsImpl.java` - Implementation of statistics logic
- `src/main/java/com/realtime/statistics/StatisticsView.java` - View for statistics output

## Requirements

- Java 8+
- Spring Boot

## License