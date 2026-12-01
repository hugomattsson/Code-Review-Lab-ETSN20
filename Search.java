import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Search {
    

    public static void main(String[] args){
        if (args.length != 2){
            System.out.println("Input: Java Search pattern filename");
            System.exit(2);
        }

        String pattern = args[0];
        String filepath = args[1];

        File file = new File(filepath);

        try {
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()){
                String line = sc.nextLine();
                if (line.toLowerCase().contains(pattern)) {
                    System.out.println(line);
                }
            }
            sc.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            System.exit(2);
        }
        
    }
}
