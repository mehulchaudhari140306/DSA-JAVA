import java.util.*;
public class primeno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n == 2) {
            System.out.println("The Number is Prime");
            return;
        }

        if (n <= 1) {
            System.out.println("The Number is not Prime");
            return;
        }

        boolean isPrime = true;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                isPrime = false;
                break;  // no need to check further
            }
        }

        if (isPrime) {
            System.out.println("The Number is Prime");
        } else {
            System.out.println("The Number is not Prime");
        }
        
    }
    
}
