public class EmployeeTest {
    public static void main(String[] args) {
        // Membuat array Employee
        Employee[] staff = new Employee[3];
        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Employee("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);

        // Menampilkan data sebelum pengurutan
        System.out.println("Sebelum pengurutan:");
        for (Employee e : staff) {
            System.out.println(e);
        }

        // Memanggil shell_sort untuk mengurutkan berdasarkan salary
        Sortable.shell_sort(staff);

        // Menampilkan data setelah pengurutan
        System.out.println("\nSetelah pengurutan berdasarkan salary:");
        for (Employee e : staff) {
            System.out.println(e);
        }

        // Menguji metode compare secara langsung
        System.out.println("\nMenguji metode compare:");
        System.out.println("Perbandingan Antonio Rossi vs Maria Bianchi: " +
                staff[0].compare(staff[1]));
    }
}