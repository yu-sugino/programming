import java.io.File;
import java.io.IOException;

public class FileClassStudy {
    public static void main(String[] args) throws IOException{
        File current = new File(".");
        System.out.println(current.getCanonicalPath());

        File newDir = new File("new_folder");
        if(!newDir.exists()){
            newDir.mkdir();
            System.out.println("フォルダ作成："+newDir.getName());
        }

        File example = new File("example.txt");
        System.out.println("Is example.txt exists?: "+example.exists());
    }
}
