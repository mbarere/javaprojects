package File_handling;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReader230 {
    public static void main(String [] args) throws FileNotFoundException { // exception incase File is not found

        File file = new File("/Users/Administrator/Desktop/lezing.txt");
        Scanner scan = new Scanner(file);
        System.out.println(scan.nextLine());

        // while loop for making the code to read any other line left
        while(scan.hasNextLine()) {
            System.out.println(scan.nextLine());
        }
    }
}
