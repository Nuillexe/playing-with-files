import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args)throws IOException {
        Scanner scanner=new Scanner(System.in);
        FileWriter fileWriter= new FileWriter("TestFile");//Create(need to throws IOExcetion file and write something it
        File file = new File("TestFile");
        System.out.println(DataFile(file));

        String text=" ";
        System.out.println("Type something to put to in"+file.getPath()+". Type \"bye bye \" to finish" +
                "your text");
        while (!text.equals("bye bye")){
            text=scanner.nextLine();
            fileWriter.write(text);
        }
        scanner.close();

        fileWriter.close();
        Scanner scannerFile= new Scanner(file);
        FileReader fileReader= new FileReader(file);
        int data=fileReader.read();
        while (data!=-1){
            System.out.print((char) data);
            data=fileReader.read();
        }
        scannerFile.close();
    }

    static String DataFile(File file){
        return "The file "+file.getPath()+"...\n" +
                "Exist: "+file.exists()+"\n" +
                "Can be read: "+ file.canRead()+"\n"+
                "Can be modified:"+ file.canWrite()+"\n"+
                "Is a directory:"+file.isDirectory()+"\n";
    }
}

