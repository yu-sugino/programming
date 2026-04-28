import java.util.Date;
import java.util.Random;

public class PackageSample {
    public static void main(String[] args) {
        Random rand = new Random();
        Date nowtime = new Date();
        System.out.println(nowtime);

        var arr = new int[rand.nextInt(20)+1];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(20);
        }
        for(int number : arr){
            System.out.println(number);
        }
        
        

    }
}
