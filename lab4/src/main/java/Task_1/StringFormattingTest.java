package Task_1;

public class StringFormattingTest {
    public static void demonstratePlatformDependency() {
        System.out.println("=== Тест форматирования с разными переводами строк ===");

        System.out.println("Строка с UNIX-переводом (\\n):");
        System.out.printf("%s\n", "текст1");

        System.out.println("Строка с универсальным переводом (%n):");
        System.out.printf("%s%n", "текст2");

        System.out.println("Строка с println:");
        System.out.println("текст3");
    }

    public static void generateFileOutput() {
        // Метод для генерации вывода в файл для последующего анализа
        System.out.printf("Line1\\n");
        System.out.printf("Line2%n");
        System.out.println("Line3");
    }
}