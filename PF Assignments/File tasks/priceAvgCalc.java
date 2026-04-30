import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class priceAvgCalc {
    public static void main(String[] args) throws IOException {
        Path filepath = Path.of("D:\\Study\\Programming Fundamentals\\File tasks\\price.csv");
        String filecontent = Files.readString(filepath);
        System.out.println(filecontent);
        String[] rows = filecontent.split("\n");
        double sum = 0, avg = 0;
        for (int i = 1; i < rows.length; i++) {
            String[] cols = rows[i].split(",");
            double price = Double.parseDouble(cols[1].trim());
            sum += price;
            avg = sum / i;

        }
        System.out.println("The average price is: " + avg + "PKR");
    }
}
