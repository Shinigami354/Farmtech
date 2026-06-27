import java.time.Year;

/**
 * Класс Worker представляет сотрудника ООО «ФАРМТЕК».
 */
public class Worker {
    private String fullName;
    private String position;
    private double salary;
    private int startYear;
    private String department;

    // Конструктор по умолчанию
    public Worker() {
        this.fullName = "";
        this.position = "";
        this.salary = 0.0;
        this.startYear = Year.now().getValue();
        this.department = "";
    }

    // Конструктор со всеми параметрами
    public Worker(String fullName, String position, double salary, int startYear, String department) {
        this.fullName = fullName;
        this.position = position;
        this.salary = salary;
        this.startYear = startYear;
        this.department = department;
    }

    // Конструктор с параметрами fullName, position, startYear
    public Worker(String fullName, String position, int startYear) {
        this(fullName, position, 0.0, startYear, "не указано");
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getStartYear() {
        return startYear;
    }

    public void setStartYear(int startYear) {
        this.startYear = startYear;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Выводит полную информацию о работнике.
     */
    public void displayInfo() {
        int currentYear = Year.now().getValue();
        System.out.println("------------------------------");
        System.out.println("ФИО: " + fullName);
        System.out.println("Должность: " + position);
        System.out.println("Подразделение: " + department);
        System.out.println("Зарплата: " + String.format("%.2f", salary) + " руб.");
        System.out.println("Год поступления: " + startYear);
        System.out.println("Стаж: " + calculateExperience(currentYear) + " лет");
        System.out.println("------------------------------");
    }

    /**
     * Рассчитывает стаж работы сотрудника на указанный год.
     */
    public int calculateExperience(int currentYear) {
        int experience = currentYear - startYear;
        return experience >= 0 ? experience : 0;
    }

    /**
     * Возвращает true, если стаж работника больше переданного значения.
     */
    public boolean hasExperienceMoreThan(int years, int currentYear) {
        return calculateExperience(currentYear) > years;
    }

    /**
     * Условный аналог деструктора.
     * В Java память освобождается сборщиком мусора.
     */
    public void close() {
        // Здесь можно добавить очистку ресурсов, если они появятся.
        // В Java явного деструктора нет, освобождение памяти выполняет GC.
    }
}
