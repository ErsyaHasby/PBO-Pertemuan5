public class TestGoods {
    public static void main(String[] args) {
        Food food = new Food("Chocolate", 10.0, 250);
        Toy toy = new Toy("Lego Set", 50.0, 7);
        Book book = new Book("Java Programming", 100.0, "James Gosling");

        System.out.println("=== Food ===");
        food.display();

        System.out.println("\n=== Toy ===");
        toy.display();
        System.out.println("Tax: " + toy.calculateTax());

        System.out.println("\n=== Book ===");
        book.display();
        System.out.println("Tax: " + book.calculateTax());
    }
}
