public class FizzBuzz {
    public static void main(String[] args) {
        String fizzbuzz = "FizzBuzz";
        String fizz = "Fizz";
        String buzz = "Buzz";
        for (int i = 1; i < 101; i++) {
            if (i % 3 == 0){
                if(i % 5 == 0){
                    System.err.printf("%10s", fizzbuzz);
                } else{
                    System.out.printf("%10s", fizz);
                }
                
                if (i % 10 == 0) System.out.println();
                continue;
            }
            if(i % 5 == 0){
                System.out.printf("%10s", buzz);
                if (i % 10 == 0) System.out.println();
                continue;
            }

            System.err.printf("%10d", i);
            
        }

        
    }
}
