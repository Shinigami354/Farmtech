import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class TestRunner {
    public static void main(String[] args) {
        System.out.println("Запуск JUnit тестов...");
        Result result = JUnitCore.runClasses(WorkerTest.class, WorkerServiceTest.class);

        for (Failure failure : result.getFailures()) {
            System.out.println("Ошибка: " + failure.toString());
        }

        System.out.println("--------------------------------");
        System.out.println("Всего тестов: " + result.getRunCount());
        System.out.println("Успешно: " + (result.getRunCount() - result.getFailureCount() - result.getIgnoreCount()));
        System.out.println("Неудач: " + result.getFailureCount());
        System.out.println("Пропущено: " + result.getIgnoreCount());
        System.out.println(result.wasSuccessful() ? "ALL TESTS PASSED" : "SOME TESTS FAILED");
    }
}
