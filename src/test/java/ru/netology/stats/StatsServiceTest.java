package ru.netology.stats;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatsServiceTest {

    long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    public void shouldGetSumSales() {
        StatsService service = new StatsService();

        long expectedSum = 180;
        long actualSum = service.getSumSales(sales);

        Assertions.assertEquals(expectedSum, actualSum);
    }

    @Test
    public void shouldGetAverageSales() {
        StatsService service = new StatsService();

        long expectedAverage = 15;
        long actualAverage = service.getAverageSales(sales);

        Assertions.assertEquals(expectedAverage, actualAverage);
    }

    @Test
    public void shouldGetMaxSalesMonth() {
        StatsService service = new StatsService();

        int expectedMax = 8;
        int actualMax = service.maxSales(sales);

        Assertions.assertEquals(expectedMax, actualMax);
    }

    @Test
    public void shouldGetMinSalesMonth() {
        StatsService service = new StatsService();

        int expectedMin = 9;
        int actualMin = service.minSales(sales);

        Assertions.assertEquals(expectedMin, actualMin);
    }

    @Test
    public void shouldGetMonthsUnderAverage() {
        StatsService service = new StatsService();

        int expectedUnder = 5;
        int actualUnder = service.monthsUnderAverage(sales);

        Assertions.assertEquals(expectedUnder, actualUnder);
    }

    @Test
    public void shouldGetMonthsOverAverage() {
        StatsService service = new StatsService();

        int expectedOver = 5;
        int actualOver = service.monthsOverAverage(sales);

        Assertions.assertEquals(expectedOver, actualOver);
    }
}
