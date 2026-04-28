import java.util.Arrays;

public class BasicMethod {
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));  // [1, 2, 5, 8]

        System.out.println(Math.abs(-10));  // 10

        int a = -10;
        int b = 33;
        System.out.println(Math.abs(a)+Math.abs(b));

        isPalindrome("しんぶんし");
        isPalindrome("ぶんしんし");

        Listing("たいち", "しゅうご", "おぐり");

        System.out.println("4+5+6+7は"+MathMachine(4,5,6,7));
    }

    public static void isPalindrome(String a){
        String reversed = new StringBuilder(a).reverse().toString();
        if (a.equals(reversed)){
            System.out.println("「"+a+"」は回文です");
        } else{
            System.out.println("「"+a+"」は回文ではないです");
        }
    }

    public static void Listing(String... members){
        for(String member : members){
            System.out.print(member+"さん ");
        }
        System.out.println();
    }

    public static double MathMachine(int... numbers){
        double result = 0;
        for(int number : numbers){
            result += (double)number;
        }
        return result;

    }


}