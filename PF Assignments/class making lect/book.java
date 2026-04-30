public class book {
    String title;
    String author;
    boolean isAvailable;

    void borrow() {
        if (!isAvailable) {
            System.out.println("Book is not available");
        } else {
            System.out.println("Book is available. Borrowing " + title + " by " + author);
            isAvailable = false;
        }
    }
}
