package Task_1;//NumericTypesDemo
//public class Application {
 //   public static void main(String[] arguments) {
   //     System.out.println("=== Тест 1: Преобразование типов ===");
     //   NumericTypesDemo.demonstrateTypeConversion();
//
  //      System.out.println("\n=== Тест 2: Обработка null ===");
    //    NumericTypesDemo.testNullHandling();
//
  //      System.out.println("\n=== Тест 3: Получение значения ===");
    //    double result = NumericTypesDemo.retrieveValue(-1);
      //  System.out.println("Результат: " + result);
//}
//}

//DateFormatConcurrencyTest
//public class Application {
 //   public static void main(String[] arguments) {
   //     System.out.println("=== Тест потокобезопасности DateFormat (с парсингом) ===");
   //     DateFormatConcurrencyTest.executeConcurrentFormatting();
  //  }
//}


//BigDecimalPrecisionTest
//public class Application {
 //   public static void main(String[] arguments) {
   //     BigDecimalPrecisionTest.demonstrateInitializationIssue();
   //     BigDecimalPrecisionTest.demonstrateComparisonProblem();
  //  }
//}

//StringFormattingTest
import java.io.*;

public class Application {
    public static void main(String[] arguments) {
        // Запускаем обычный вывод в консоль
        StringFormattingTest.demonstratePlatformDependency();

        // Дополнительно: запись в файл напрямую
        writeToFileDirectly();
    }

    public static void writeToFileDirectly() {
        try (PrintWriter writer = new PrintWriter("direct_output.txt", "UTF-8")) {
            writer.println("=== Прямая запись в файл ===");
            writer.printf("Line1\\n");
            writer.printf("Line2%n");
            writer.println("Line3");
            System.out.println("Файл direct_output.txt создан успешно!");
        } catch (Exception e) {
            System.err.println("Ошибка при записи в файл: " + e.getMessage());
        }
    }
}