import java.io.File;

public class FileCheck {
    public static void main(String[] args) {
        File file = new File("example.txt"); // Replace with your path

        if (!file.exists()) {
            System.out.println("The path does not exist.");
        } else if (file.isFile()) {
            System.out.println("It is a file.");
        } else if (file.isDirectory()) {
            System.out.println("It is a directory.");
        }
    }
}