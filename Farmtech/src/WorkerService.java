import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.time.Year;

/**
 * Сервис для работы со списком сотрудников.
 */
public class WorkerService {
    private List<Worker> workers;

    public WorkerService() {
        this.workers = new ArrayList<>();
    }

    public void addWorker(Worker worker) {
        if (worker != null) {
            workers.add(worker);
            System.out.println("Работник добавлен в справочник.");
        }
    }

    public void showAllWorkers() {
        if (workers.isEmpty()) {
            System.out.println("Справочник пуст. Добавьте сотрудников через меню.");
            return;
        }
        System.out.println("Список всех сотрудников:");
        for (Worker worker : workers) {
            worker.displayInfo();
        }
    }

    public void showWorkersWithExperienceMoreThan(int years) {
        int currentYear = Year.now().getValue();
        List<Worker> result = workers.stream()
                .filter(worker -> worker.hasExperienceMoreThan(years, currentYear))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Работников с таким стажем не найдено.");
            return;
        }

        System.out.println("Сотрудники со стажем более " + years + " лет:");
        for (Worker worker : result) {
            worker.displayInfo();
        }
    }

    public void showWorkersByDepartment(String department) {
        List<Worker> result = workers.stream()
                .filter(worker -> worker.getDepartment().equalsIgnoreCase(department.trim()))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Работники указанного подразделения не найдены.");
            return;
        }

        System.out.println("Сотрудники подразделения: " + department + ":");
        for (Worker worker : result) {
            worker.displayInfo();
        }
    }

    public void showAverageSalary() {
        if (workers.isEmpty()) {
            System.out.println("Невозможно рассчитать среднюю зарплату. Справочник пуст.");
            return;
        }
        double average = workers.stream()
                .mapToDouble(Worker::getSalary)
                .average()
                .orElse(0.0);
        System.out.println("Средняя зарплата по всем сотрудникам: " + String.format("%.2f", average) + " руб.");
    }

    public boolean isEmpty() {
        return workers.isEmpty();
    }
}
