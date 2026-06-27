import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.Year;

import static org.junit.Assert.*;

public class WorkerServiceTest {
    private WorkerService service;
    private final int currentYear = Year.now().getValue();

    @Before
    public void setUp() {
        service = new WorkerService();
    }

    @Test
    public void testAddWorkerAndIsEmpty() {
        assertTrue(service.isEmpty());
        service.addWorker(new Worker("Шувалов А.В.", "менеджер по продажам", 50000.0, currentYear - 3, "отдел продаж"));
        assertFalse(service.isEmpty());
    }

    @Test
    public void testShowAllWorkers() {
        service.addWorker(new Worker("Шувалов А.В.", "менеджер по продажам", 50000.0, currentYear - 3, "отдел продаж"));
        ByteArrayOutputStream output = captureOutput(service::showAllWorkers);
        String printed = output.toString();

        assertTrue(printed.contains("Список всех сотрудников:"));
        assertTrue(printed.contains("Шувалов А.В."));
    }

    @Test
    public void testShowWorkersWithExperienceMoreThan() {
        service.addWorker(new Worker("Шувалов А.В.", "менеджер по продажам", 50000.0, currentYear - 5, "отдел продаж"));
        service.addWorker(new Worker("Петров П.П.", "логист", 60000.0, currentYear - 2, "логистика"));

        ByteArrayOutputStream output = captureOutput(() -> service.showWorkersWithExperienceMoreThan(3));
        String printed = output.toString();

        assertTrue(printed.contains("Сотрудники со стажем более 3 лет:"));
        assertTrue(printed.contains("Шувалов А.В."));
        assertFalse(printed.contains("Петров П.П."));
    }

    @Test
    public void testShowWorkersByDepartment() {
        service.addWorker(new Worker("Шувалов А.В.", "менеджер по продажам", 50000.0, currentYear - 5, "отдел продаж"));
        service.addWorker(new Worker("Петров П.П.", "логист", 60000.0, currentYear - 2, "логистика"));

        ByteArrayOutputStream output = captureOutput(() -> service.showWorkersByDepartment("логистика"));
        String printed = output.toString();

        assertTrue(printed.contains("Сотрудники подразделения: логистика:"));
        assertTrue(printed.contains("Петров П.П."));
        assertFalse(printed.contains("Шувалов А.В."));
    }

    @Test
    public void testShowAverageSalary() {
        service.addWorker(new Worker("Шувалов А.В.", "менеджер по продажам", 50000.0, currentYear - 5, "отдел продаж"));
        service.addWorker(new Worker("Петров П.П.", "логист", 70000.0, currentYear - 2, "логистика"));

        ByteArrayOutputStream output = captureOutput(service::showAverageSalary);
        String printed = output.toString();

        assertTrue(printed.contains("Средняя зарплата по всем сотрудникам:"));
        assertTrue(printed.contains("60000"));
        assertTrue(printed.contains("руб"));
    }

    private ByteArrayOutputStream captureOutput(Runnable action) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));
        try {
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return output;
    }
}
