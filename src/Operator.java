public class Operator {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        System.out.println("加算: " + (a+b));
        System.out.println("割り算: "+(a/b));
        System.out.println("余り: "+(a%b));

        double power = Math.pow(a, b);
        System.out.println("累乗: " + power);

        int x = 10;
        x += 5;
        System.out.println("x += 5:" +x);

        x *=2;
        System.out.println("x *= 2:"+x);

        a = 10;
        b = 5;
        System.out.println("a > b:" + (a > b));
        System.out.println("a == b:" + (a == b));

        x = 15;
        System.out.println(10 < x && x < 20);
        System.out.println(!(x == 15));

        a = 0b1100;
        b = 0b1010;

        System.out.println("a & b:" + Integer.toBinaryString(a & b));
        System.out.println("a << 1:" + Integer.toBinaryString(a << 1));
        
    }
}
