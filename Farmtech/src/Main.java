import java.time.Year;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final List<String> DEPARTMENTS = Arrays.asList(
            "отдел продаж",
            "клиентская поддержка",
            "логистика",
            "складской учет",
            "бухгалтерия",
            "документооборот",
            "маркетинг",
            "IT-поддержка");

    private static final List<String> POSITIONS = Arrays.asList(
            "менеджер по продажам",
            "специалист клиентской поддержки",
            "логист",
            "специалист складского учета",
            "бухгалтер",
            "специалист по документообороту",
            "маркетолог",
            "IT-специалист",
            "руководитель отдела");

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        WorkerService workerService = new WorkerService();
        boolean running = true;

        System.out.println("Кадровый мини-справочник ООО 'ФАРМТЕК'");

        while (running) {
            printMenu();
            int choice = readInt("Выберите пункт меню:", 0, 5);

            switch (choice) {
                case 1:
                    addWorker(workerService);
                    break;
                case 2:
                    workerService.showAllWorkers();
                    break;
                case 3:
                    findByExperience(workerService);
                    break;
                case 4:
                    findByDepartment(workerService);
                    break;
                case 5:
                    workerService.showAverageSalary();
                    break;
                case 0:
                    running = false;
                    System.out.println("Выход из программы.");
                    break;
                default:
                    System.out.println("Неверный пункт меню. Попробуйте снова.");
            }
        }

        SCANNER.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Добавить работника");
        System.out.println("2. Показать всех работников");
        System.out.println("3. Найти работников по стажу");
        System.out.println("4. Найти работников по подразделению");
        System.out.println("5. Показать среднюю зарплату");
        System.out.println("0. Выход");
    }

    private static void addWorker(WorkerService workerService) {
        System.out.println("Добавление нового работника.");
        String fullName = readNonEmptyString("Введите фамилию и инициалы:");
        String position = readOption("Введите должность:", POSITIONS);
        double salary = readDouble("Введите зарплату:", 0, Double.MAX_VALUE);
        int startYear = readInt("Введите год поступления на работу:", 1900, Year.now().getValue());
        String department = readOption("Введите подразделение:", DEPARTMENTS);

        Worker worker = new Worker(fullName, position, salary, startYear, department);
        workerService.addWorker(worker);
    }

    private static void findByExperience(WorkerService workerService) {
        if (workerService.isEmpty()) {
            System.out.println("Справочник пуст. Сначала добавьте сотрудников.");
            return;
        }
        int years = readInt("Введите минимальный стаж (лет):", 0, Year.now().getValue());
        workerService.showWorkersWithExperienceMoreThan(years);
    }

    private static void findByDepartment(WorkerService workerService) {
        if (workerService.isEmpty()) {
            System.out.println("Справочник пуст. Сначала добавьте сотрудников.");
            return;
        }
        String department = readOption("Введите название подразделения:", DEPARTMENTS);
        workerService.showWorkersByDepartment(department);
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            String input = SCANNER.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Ввод не может быть пустым. Попробуйте снова.");
        }
    }

    private static String readOption(String prompt, List<String> options) {
        System.out.println(prompt);
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i));
        }
        while (true) {
            System.out.print("Введите номер или точное название: ");
            String input = SCANNER.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Ввод не может быть пустым. Попробуйте снова.");
                continue;
            }
            try {
                int option = Integer.parseInt(input);
                if (option >= 1 && option <= options.size()) {
                    return options.get(option - 1);
                }
            } catch (NumberFormatException ignored) {
                // Не число — проверим совпадение с названием.
            }
            for (String value : options) {
                if (value.equalsIgnoreCase(input)) {
                    return value;
                }
            }
            System.out.println("Некорректный вариант. Выберите из списка, пожалуйста.");
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt + " ");
            String input = SCANNER.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.println("Значение должно быть от " + min + " до " + max + ". Попробуйте снова.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите корректное целое число.");
            }
        }
    }

    private static double readDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt + " ");
            String input = SCANNER.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value < min || value > max) {
                    System.out.println("Значение должно быть не меньше " + min + ". Попробуйте снова.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите корректное число.");
            }
        }
    }
}
