public class ManagersTest {
    public static void main(String[] args) {
        // Membuat array Managers
        Managers[] managers = new Managers[3];
        managers[0] = new Managers("John Doe", 3000000, 1, 1, 1990, 500000);
        managers[1] = new Managers("Jane Smith", 2500000, 1, 2, 1992, 700000);
        managers[2] = new Managers("Bob Johnson", 2000000, 1, 3, 1994, 600000);

        // Menampilkan data sebelum pengurutan
        System.out.println("Sebelum pengurutan:");
        for (Managers m : managers) {
            System.out.println(m);
        }

        // Memanggil shell_sort untuk mengurutkan berdasarkan total (salary + bonus)
        Sortable.shell_sort(managers);

        // Menampilkan data setelah pengurutan
        System.out.println("\nSetelah pengurutan berdasarkan total (salary + bonus):");
        for (Managers m : managers) {
            System.out.println(m);
        }
    }
}