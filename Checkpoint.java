import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Checkpoint {
    public static void main(String[] args){
        String userName = GameRunner.getUserName();
        File file = new File("users.txt");

        try {
            FileWriter writer = new FileWriter(file);
            writer.write(userName);
            writer.close();

            Scanner sc = new Scanner(file);
            System.out.println("User name from file: " + sc.nextLine());
            sc.close();
        } catch (Exception e) {
            System.out.println("An error occurred." + e.getMessage());
        }
    }
}