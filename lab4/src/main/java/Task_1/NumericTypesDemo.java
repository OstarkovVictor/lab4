package Task_1;

import java.util.Random;

public class NumericTypesDemo {
    private static Random randomizer = new Random();
    private static double[] testValues = {1.0, 2.0, 3.0};

    public static void demonstrateTypeConversion() {
        boolean condition = randomizer.nextBoolean();
        Number result = condition ? Integer.valueOf(1) : Double.valueOf(2.0);
        System.out.printf("Результат преобразования: %f%n", result);
    }

    public static void testNullHandling() {
        while(true) {
            try {
                boolean firstCondition = randomizer.nextBoolean();
                boolean secondCondition = randomizer.nextBoolean();
                Integer value = firstCondition ? 1 : secondCondition ? 2 : null;
                System.out.printf("Полученное значение: %d%n", value);
            } catch (Exception error) {
                System.out.printf("Произошла ошибка: %s%n", error.getMessage());
                break;
            }
        }
    }

    public static double retrieveValue(int index) {
        try {
            return (index < 0 || index >= testValues.length) ? null : testValues[index];
        } catch (Exception error) {
            System.out.printf("Ошибка при получении значения: %s%n", error.getMessage());
            return 0.0;
        }
    }
}
