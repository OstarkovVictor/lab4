package Task_1;

import java.math.BigDecimal;

public class BigDecimalPrecisionTest {
    public static void demonstrateInitializationIssue() {
        System.out.println("=== Тест 1: Проблема инициализации через double ===");
        BigDecimal impreciseValue = new BigDecimal(0.1);
        System.out.println("Значение с потерей точности: " + impreciseValue);

        BigDecimal preciseValue = new BigDecimal("0.1");
        System.out.println("Точное значение через строку: " + preciseValue);
    }

    public static void demonstrateComparisonProblem() {
        System.out.println("\n=== Тест 2: Проблема сравнения через equals ===");
        BigDecimal firstValue = new BigDecimal("1.10");
        BigDecimal secondValue = new BigDecimal("1.100");

        System.out.println("Значение 1: " + firstValue);
        System.out.println("Значение 2: " + secondValue);
        System.out.println("equals сравнение: " + firstValue.equals(secondValue));
        System.out.println("compareTo сравнение: " + (firstValue.compareTo(secondValue) == 0));
    }
}