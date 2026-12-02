import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Search {
    

    public static void main(String[] args){
        if (args.length != 2){
            System.out.println("Input: Java Search pattern filename");
            System.exit(2);
        }
        if (args[0] != null && args[1] != null) {
            String pattern = args[0]; //the string the obtained lines should contain
            String filepath = args[1]; 

            File file = new File(filepath);
            
            try { //try-catch in case loading scanner would fail
                Scanner sc = new Scanner(file);
                while (sc.hasNextLine()){
                    String line = sc.nextLine();
                    if (line.toLowerCase().contains(pattern)) {
                        System.out.println(line);
                    }
                }
                sc.close();
            } catch (FileNotFoundException e) {
                System.out.println("The file was not found:" + e.toString());
                System.exit(2);
            }
        }
    }
}
