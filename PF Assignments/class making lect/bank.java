public class bank {
    String accountName;
    String accountType;
    String action;
    int currentBalance;

    void banking(int amount) {
        if (action.equals("withdraw")) {
            currentBalance = currentBalance - amount;
            System.out.println("now the current balance is: " + currentBalance);
        }
        if (action.equals("deposit")) {
            currentBalance = currentBalance + amount;
            System.out.println("now the current balance is: " + currentBalance);
        }
    }

}
