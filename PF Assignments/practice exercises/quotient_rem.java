public class quotient_rem {
    public static void main(String[] args) {
        int dividend = 12, divisor = 2, quotient = 0;
        while (dividend >= divisor) {

            quotient++;
            dividend -= divisor;
        }

        System.out.println("The quotient is " + quotient + " and the remainder is " + dividend);
    }
}
