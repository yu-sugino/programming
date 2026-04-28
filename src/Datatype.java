public class Datatype {
    public static void main(String[] args){
        int a = 10;
        int b = -5;
        int c = 0;
        System.out.println(a+b-c);

        System.out.println(10/3);
        System.out.println(10/3.0);

        double x = 3.14;
        double y = 0.1+0.2;
        System.out.println(y + " " + x);

        int i = (int) 3.99;
        double d = (double) 10;

        System.out.println(i + " " + d);

        String text = "Hello, World!";
        System.out.println(text);
        
        System.out.println("HI".repeat(10));
        System.out.println(text.length());

        String text2 = "Java";
        System.out.println(text2.toUpperCase());
        System.out.println(text2.toLowerCase());

        int aa = 5;
        int bb = 10;
        System.out.println(aa > bb);
        System.out.println(aa == bb);

        String name = null;
        System.out.println(name);
    }
}
