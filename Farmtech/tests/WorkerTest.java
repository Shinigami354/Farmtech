import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.Year;

import static org.junit.Assert.*;

public class WorkerTest {
    private Worker worker;
    private final int currentYear = Year.now().getValue();

    @Before
    public void setUp() {
        worker = new Worker("Шувалов А.В.", "менеджер по продажам", 55000.0, currentYear - 4, "отдел продаж");
    }

    @Test
    public void testGettersAndSetters() {
        assertEquals("Шувалов А.В.", worker.getFullName());
        assertEquals("менеджер по продажам", worker.getPosition());
        assertEquals(55000.0, worker.getSalary(), 0.01);
        assertEquals(currentYear - 4, worker.getStartYear());
        assertEquals("отдел продаж", worker.getDepartment());

        worker.setFullName("Петров П.П.");
        worker.setPosition("логист");
        worker.setSalary(62000.0);
        worker.setStartYear(currentYear - 2);
        worker.setDepartment("логистика");

        assertEquals("Петров П.П.", worker.getFullName());
        assertEquals("логист", worker.getPosition());
        assertEquals(62000.0, worker.getSalary(), 0.01);
        assertEquals(currentYear - 2, worker.getStartYear());
        assertEquals("логистика", worker.getDepartment());
    }

    @Test
    public void testCalculateExperience() {
        assertEquals(4, worker.calculateExperience(currentYear));
    }

    @Test
    public void testHasExperienceMoreThan() {
        assertTrue(worker.hasExperienceMoreThan(2, currentYear));
        assertFalse(worker.hasExperienceMoreThan(10, currentYear));
    }

    @Test
    public void testDisplayInfoOutput() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));
        try {
            worker.displayInfo();
        } finally {
            System.setOut(originalOut);
        }

        String printed = output.toString();
        assertTrue(printed.contains("Шувалов А.В."));
        assertTrue(printed.contains("менеджер по продажам"));
        assertTrue(printed.contains("отдел продаж"));
        assertTrue(printed.contains("Стаж:"));
    }
}
