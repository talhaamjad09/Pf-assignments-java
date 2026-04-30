import java.util.Scanner;

public class lecture {
    public static void main(String[] args) {
        // book book1 = new book();
        // book book2 = new book();
        // book1.title = "The Great Gatsby";
        // book1.author = "carl";
        // book1.isAvailable = false;
        // book1.borrow();

        // book2.title = "The God father";
        // book2.author = "Someone idk";
        // book2.isAvailable = true;
        // book2.borrow();
        bank account1 = new bank();
        Scanner ki = new Scanner(System.in);
        account1.accountName = "ELONMUST";
        account1.currentBalance = 70000000;
        System.out.println("Do you wanna withdraw or deposit");
        account1.action = ki.nextLine();
        System.out.println("Whatt is the amount?");
        int amount = ki.nextInt();
        account1.banking(amount);
        ki.close();

    }
}
