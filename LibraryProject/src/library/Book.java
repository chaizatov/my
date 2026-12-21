package library;

public class Book {

    private static int totalBooks = 0;


    private String title;
    private String author;
    private int pages;
    private double price;
    private boolean available;


    public Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.pages = 1;
        this.price = 0;
        this.available = true;
        totalBooks++;
    }


    public Book(String title, String author, int pages, double price, boolean available) {
        this();
        this.title = title;
        this.author = author;
        setPages(pages);
        setPrice(price);
        this.available = available;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }


    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            System.out.println("Error: pages must be more than 0. Old value is kept.");
        }
    }

    public double getPrice() {
        return price;
    }


    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Error: price cannot be negative. Old value is kept.");
        }
    }


    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getInfo() {
        String status = available ? "available" : "borrowed";
        return "\"" + title + "\" by " + author + ", " + pages + " pages, "
                + price + " KZT, " + status;
    }

    public boolean borrow() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }

    public boolean returnBook() {
        if (!available) {
            available = true;
            return true;
        }
        return false;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}
