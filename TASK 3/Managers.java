public class Managers extends Employee {
    private double bonus;

    public Managers(String name, double salary, int day, int month, int year, double bonus) {
        super(name, salary, day, month, year);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public int compare(Sortable b) {
        if (!(b instanceof Managers)) {
            throw new IllegalArgumentException("Cannot compare with non-Manager object");
        }
        Managers mb = (Managers) b;
        double totalThis = this.getSalary() + this.bonus;
        double totalOther = mb.getSalary() + mb.bonus;
        if (totalThis < totalOther) return -1;
        if (totalThis > totalOther) return 1;
        return 0;
    }

    @Override
    public String toString() {
        return "Manager{name=" + getName() + ", salary=" + getSalary() + 
               ", bonus=" + bonus + ", hireDate=" + super.toString().split("hireDate=")[1];
    }
}