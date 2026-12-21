package library;

public class Reader {
    private static final int MAX_BOOKS = 3;

    private String name;
    private int age;
    private int booksBorrowed;
    private boolean hasMembership;

    public Reader() {
        this.name = "Unknown";
        this.age = 18;
        this.booksBorrowed = 0;
        this.hasMembership = false;
    }

    public Reader(String name, int age, int booksBorrowed, boolean hasMembership) {
        this.name = name;
        setAge(age);
        setBooksBorrowed(booksBorrowed);
        this.hasMembership = hasMembership;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Error: age must be from 1 to 120. Old value is kept.");
        }
    }

    public int getBooksBorrowed() {
        return booksBorrowed;
    }

    public void setBooksBorrowed(int booksBorrowed) {
        if (booksBorrowed >= 0) {
            this.booksBorrowed = booksBorrowed;
        } else {
            System.out.println("Error: number of books cannot be negative. Old value is kept.");
        }
    }

    public boolean isHasMembership() {
        return hasMembership;
    }

    public void setHasMembership(boolean hasMembership) {
        this.hasMembership = hasMembership;
    }


    public String getInfo() {
        String membership = hasMembership ? "member" : "no membership";
        return name + ", age " + age + ", books borrowed: " + booksBorrowed
                + ", " + membership;
    }

    public boolean canBorrow() {
        return hasMembership && booksBorrowed < MAX_BOOKS;
    }

    public void takeBook(Book book) {
        if (!canBorrow()) {
            System.out.println(name + " cannot borrow books (no membership or limit of "
                    + MAX_BOOKS + " reached).");
        } else if (book.borrow()) {
            booksBorrowed++;
            System.out.println(name + " took the book \"" + book.getTitle() + "\".");
        } else {
            System.out.println("Book \"" + book.getTitle() + "\" is already borrowed.");
        }
    }

    public void giveBackBook(Book book) {
        if (book.returnBook()) {
            booksBorrowed--;
            System.out.println(name + " returned the book \"" + book.getTitle() + "\".");
        } else {
            System.out.println("Book \"" + book.getTitle() + "\" was not borrowed.");
        }
    }
}
