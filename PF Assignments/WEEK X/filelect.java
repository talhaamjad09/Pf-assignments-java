import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class filelect {
    public static void main(String[] args) throws IOException {
        int sum;
        Path filePath = Path.of("D:\\Study\\Programming Fundamentals\\WEEK X\\points.csv");
        String fileContent = Files.readString(filePath);
        // System.out.println(fileContent);
        String[] elements = fileContent.split(",");
        sum = 0;
        for (int i = 8; i < elements.length; i++) {

            sum = sum + elements[i];

        }
    }
}
