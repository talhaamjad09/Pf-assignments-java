import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.PrintWriter;

public class avgcalc {
    public static void main(String[] args) throws IOException {

        Path filePath = Path.of("D:\\Study\\Programming Fundamentals\\File tasks\\points.csv");
        String fileContent = Files.readString(filePath);
        System.out.println(fileContent);
        String[] rows = fileContent.split("\n");
        String headers = rows[0].trim();
        headers += ",total,average";
        PrintWriter writer = new PrintWriter("D:\\Study\\Programming Fundamentals\\File tasks\\finalpoint.csv");
        writer.println(headers);
        for (int i = 1; i < rows.length; i++) {
            String row = rows[i];
            String[] columns = row.split(",");
            int pfMarks = Integer.parseInt(columns[2]);
            int ictMarks = Integer.parseInt(columns[3]);
            int mathsMarks = Integer.parseInt(columns[4]);
            int englishMarks = Integer.parseInt(columns[5]);
            int totalMarks = pfMarks + ictMarks + mathsMarks + englishMarks;
            int average = totalMarks / 4;
            row += "," + totalMarks + ',' + average;
            writer.println(row);
        }
        writer.close();
    }
}