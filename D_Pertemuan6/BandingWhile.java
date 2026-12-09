public class BandingWhile {
    public static void main(String[] args) {
        int a = 10;
        while (a < 5) {
            System.out.println("while: " + a);
            a++;
        }
 
        int b = 10;
        do {
            System.out.println("do-while: " + b);
            b++;
        } while (b < 5);
    }
}