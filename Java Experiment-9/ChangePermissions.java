import java.io.File;

public class ChangePermissions {
    public static void main(String[] args) {
        File file = new File("example.txt"); // Replace with your file

        boolean readable = file.setReadable(true);
        boolean writable = file.setWritable(true);
        boolean executable = file.setExecutable(false);

        System.out.println("Readable: " + readable);
        System.out.println("Writable: " + writable);
        System.out.println("Executable: " + executable);
    }
}