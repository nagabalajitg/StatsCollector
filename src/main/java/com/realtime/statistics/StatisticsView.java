package com.realtime.statistics;

import java.math.BigDecimal;
import java.math.BigInteger;

public class StatisticsView {
    private int min;
    private int max;
    private String sum;
    private String count;
    private String sumOfSquares;
    private static final StatisticsView INSTANCE;
    
    static {
        INSTANCE = new StatisticsView();
    }

    private StatisticsView() {
        this.sum = null;
        this.count = null;
        this.sumOfSquares = null;
        this.min = Integer.MAX_VALUE;
        this.max = Integer.MIN_VALUE;
    }

    public static StatisticsView getInstance() {
        return INSTANCE;
    }

    public void publish(int min, int max, String count, String sum, String sumOfSquares) {
        synchronized (this) {
            this.min = min;
            this.max = max;
            this.sum = sum;
            this.count = count;
            this.sumOfSquares = sumOfSquares;
            this.sumOfSquares = sumOfSquares;
        }
    }

    public void reset () {
        synchronized (this) {
            min = Integer.MAX_VALUE;
            max = Integer.MIN_VALUE;
            sum = null;
            count = null;
            sumOfSquares = null;
        }
    }

    public int min() {
        return count == null ? 0 : min; // Return 0 if no events have been recorded
    }

    public int max() {
        return count == null ? 0 : max; // Return 0 if no events have been recorded
    }

    public float mean() {
        return count == null ? 0 : new BigInteger(sum).divide(new BigInteger(count)).floatValue(); // Return 0 if no events have been recorded
    }

    public float variance() {
        if (count == null) {
            return 0; // Return 0 if no events have been recorded
        }
        BigDecimal mean = new BigDecimal(new BigInteger(sum).divide(new BigInteger(count)));
        BigDecimal meanOfSquares = new BigDecimal(new BigInteger(sumOfSquares).divide(new BigInteger(count)));
        return meanOfSquares.subtract(mean.multiply(mean)).floatValue();
    }
}
