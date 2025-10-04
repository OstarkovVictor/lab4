package Task_1;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;

public class DateFormatConcurrencyTest {
    private static DateFormat sharedFormatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
    private static final int THREAD_COUNT = 100; // Увеличим количество потоков

    public static void executeConcurrentFormatting() {
        List<CompletableFuture<Void>> tasks =
                IntStream.range(0, THREAD_COUNT)
                        .mapToObj(i -> CompletableFuture.runAsync(DateFormatConcurrencyTest::formatAndParseDate))
                        .toList();
        CompletableFuture.allOf(tasks.toArray(new CompletableFuture[0])).join();
    }

    private static void formatAndParseDate() {
        try {
            // Сначала парсим строку, потом форматируем - это создает больше конкуренции
            Date date = sharedFormatter.parse("2024-09-18 19:19:23.000");
            String formatted = sharedFormatter.format(date);
            System.out.println(formatted);
        } catch (Exception ex) {
            System.out.println(String.format("Error: %s", ex.getMessage()));
        }
    }
}