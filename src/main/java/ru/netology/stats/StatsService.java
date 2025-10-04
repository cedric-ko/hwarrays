package ru.netology.stats;

public class StatsService {

    public long getSumSales(long[] sales) { // вычисляем общую сумму продаж за все месяцы
        long sumSales = 0; // сумма всех продаж

        for (long sum : sales) { // пройдёмся по каждому значению каждой ячейки массива
            sumSales = sumSales + sum; // к имеющейся сумме прибавляем сумму нового месяца
        }
        return sumSales; // получаем сумму всех продаж
    }

    public long getAverageSales(long[] sales) { // вычисляем среднее значение продаж
        return getSumSales(sales) / sales.length; // сумму всех продаж делим на все месяцы
    }

    public int maxSales(long[] sales) { // ищем последний месяц с пиком продаж
        int maxMonth = 0; // номер месяца с максимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) { // значит, в рассматриваемом i-м месяце продаж больше
                maxMonth = i; // запомним его как максимальный
            }
        }
        return maxMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int minSales(long[] sales) { // ищем последний месяц с самыми низкими продажами
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                minMonth = i; // запомним его как минимальный
            }
        }
        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    public int monthsUnderAverage(long[] sales) { // считаем количество месяцев с продажами ниже среднего
        int underAverage = 0; // количество месяцев с продажами ниже среднего значения

        for (long sale : sales) { // обращаемся к продажам в каждом месяце массива
            if (sale < getAverageSales(sales)) { // если в рассматриваемом i-м месяце продажи ниже среднего
                underAverage = underAverage + 1; // к количеству месяцев прибавляется и этот месяц
            }
        }
        return underAverage;
    }

    public int monthsOverAverage(long[] sales) { // считаем количество месяцев с продажами выше среднего
        int overAverage = 0; // количество месяцев с продажами выше среднего значения

        for (long sale : sales) { // обращаемся к продажам в каждом месяце массива
            if (sale > getAverageSales(sales)) { // если в рассматриваемом i-м месяце продажи выше среднего
                overAverage = overAverage + 1; // к количеству месяцев прибавляется и этот месяц
            }
        }
        return overAverage;
    }
}
