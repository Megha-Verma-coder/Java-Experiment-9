import java.io.*;

public class StudentRecordIO {
    public static void main(String[] args) {
        String filename = "students.txt";

        // Writing structured data
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            bw.write("101 Megha 9.2 A\n");
            bw.write("102 Rahul 8.5 B\n");
            bw.write("103 Priya 9.8 A\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Reading and displaying data
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("Serial No | First Name | CGPA | Grade");
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" ");
                System.out.printf("%9s | %10s | %4s | %5s%n", parts[0], parts[1], parts[2], parts[3]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}