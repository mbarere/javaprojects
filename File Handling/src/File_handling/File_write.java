package File_handling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class File_write {
    public static void main ( String [] args) throws IOException {
        File file  = new File("/Users/Administrator/Desktop/textfile.txt");
        Scanner scan = new Scanner(file);

        String fileContent = "hey";// content to be added in the file are placed between these double speech marks
        while(scan.hasNextLine()) {

            fileContent = fileContent.concat(scan.nextLine() + "\n"); //scans all the lines on the text
        }
        FileWriter writer = new FileWriter("/Users/Administrator/Desktop/lezing.txt"); //writing the scanned content to a new file
        writer.write(fileContent);
        writer.close();

    }
  // to read and write file
    //import the necessary libraries like file () class and scanner class()
    //in the isntantiated file class put the path of the file as a parameter
    //

}

