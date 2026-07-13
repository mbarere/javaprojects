package File_handling;

import java.io.File;
import java.io.IOException;

public class CreateFile {
    public static void main (String[]args) throws IOException {
        File f = new File("C:\\Users\\Administrator\\Desktop\\suilen.txt");
        if(f.createNewFile()) {  // Creates a new file
            System.out.println(f.getName() + " File created successfully"); //f.getname() used to get the name of the file before printing it out
        }
        else{
            System.out.println(f.getName() + " File already exists!!!!");
        }
        }





}
