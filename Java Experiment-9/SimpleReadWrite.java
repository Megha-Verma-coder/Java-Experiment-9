import java.io.*;

public class SimpleReadWrite {
    public static void main(String[] args) {
        String filename = "sample.txt";

        // Writing to file
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("Hello, Megha!\nWelcome to file handling.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Reading from file
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}