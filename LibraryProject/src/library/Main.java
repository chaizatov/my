package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        printTitle("1. Creating objects");

        Book book1 = new Book();
        System.out.println("Book1 (no-arg constructor): " + book1.getInfo());

        Book book2 = new Book("Abai Zholy", "Mukhtar Auezov", 640, 4500, true);
        Book book3 = new Book("Clean Code", "Robert Martin", 464, 12000.5, true);
        System.out.println("Book2 (parameterized): " + book2.getInfo());
        System.out.println("Book3 (parameterized): " + book3.getInfo());

        Reader reader1 = new Reader("Aruzhan", 19, 0, true);
        Reader reader2 = new Reader(); // no-arg constructor
        System.out.println("Reader1: " + reader1.getInfo());
        System.out.println("Reader2 (no-arg): " + reader2.getInfo());

        Librarian librarian = new Librarian("Aigerim", 3, 250000, false);
        System.out.println("Librarian: " + librarian.getInfo());

        printTitle("2. Create a book from user input");

        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        System.out.print("Enter number of pages: ");
        int pages = scanner.nextInt();
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();

        Book book4 = new Book(title, author, pages, price, true);
        System.out.println("Book4 (from user input): " + book4.getInfo());

        printTitle("3. Getters and setters");

        System.out.println("Before: " + book1.getInfo());
        book1.setTitle("The Pragmatic Programmer");
        book1.setAuthor("Andrew Hunt");
        book1.setPages(352);
        book1.setPrice(9000);
        System.out.println("After:  " + book1.getInfo());

        System.out.println("\nTrying wrong values (validation):");
        book1.setPrice(-500);
        book1.setPages(0);
        reader2.setAge(200);
        System.out.println("Book1 is still: " + book1.getInfo());

        System.out.println("\nReader2 before: " + reader2.getInfo());
        reader2.setName("Dana");
        reader2.setAge(21);
        reader2.setHasMembership(true);
        System.out.println("Reader2 after:  " + reader2.getInfo());

        printTitle("4. Methods");

        librarian.startShift();
        librarian.startShift();
        System.out.println("Level: " + librarian.getExperienceLevel());
        librarian.endShift();

        System.out.println("Can Aruzhan borrow? " + reader1.canBorrow());
        reader1.takeBook(book2);
        reader2.takeBook(book2);
        reader1.takeBook(book3);
        System.out.println(reader1.getInfo());
        System.out.println(book2.getInfo());

        reader1.giveBackBook(book2);
        reader1.giveBackBook(book2);
        System.out.println(reader1.getInfo());
        System.out.println(book2.getInfo());

        printTitle("5. Array of books");

        Book[] books = {book1, book2, book3, book4};
        double totalPrice = 0;
        int availableCount = 0;
        for (Book book : books) {
            System.out.println("- " + book.getInfo());
            totalPrice += book.getPrice();
            if (book.isAvailable()) {
                availableCount++;
            }
        }
        System.out.println("Total price of all books: " + totalPrice + " KZT");
        System.out.println("Available books: " + availableCount + " of " + books.length);

        printTitle("6. Static method");

        System.out.println("Total books created: " + Book.getTotalBooks());

        scanner.close();
    }

    private static void printTitle(String text) {
        System.out.println("\n===== " + text + " =====");
    }
}
