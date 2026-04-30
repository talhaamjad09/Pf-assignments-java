import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;

public class gpacalc {
    public static void main(String[] args) throws IOException {
        Path filePath = Path.of("D:\\Study\\Programming Fundamentals\\File tasks\\sturesult.csv");
        PrintWriter writer = new PrintWriter("D:\\Study\\Programming Fundamentals\\File tasks\\honor_students.csv");
        String fileContent = Files.readString(filePath);
        System.out.println(fileContent);
        String[] rows = fileContent.split("\n");
        writer.println(rows[0].trim());
        for (int i = 1; i < rows.length; i++) {
            String[] cols = rows[i].split(",");
            double gpa = Double.parseDouble(cols[3].trim());
            if (gpa > 3) {
                writer.println(rows[i].trim());
            }
        }
        writer.close();

    }
}
