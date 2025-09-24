public class Employee extends Sortable {
    private String name;
    private double salary;
    private int day, month, year;

    public Employee(String name, double salary, int day, int month, int year) {
        this.name = name;
        this.salary = salary;
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public double getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    @Override
    public int compare(Sortable b) {
        if (!(b instanceof Employee)) {
            throw new IllegalArgumentException("Cannot compare with non-Employee object");
        }
        Employee eb = (Employee) b;
        if (this.salary < eb.salary) return -1;
        if (this.salary > eb.salary) return 1;
        return 0;
    }

    @Override
    public String toString() {
        return "Employee{name=" + name + ", salary=" + salary + ", hireDate=" + day + "/" + month + "/" + year + "}";
    }
}