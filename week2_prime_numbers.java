import java.util.Scanner;

public class week2_prime_numbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read the upper limit
        long limit = scanner.nextInt();

        // Counter of prime number
        long cnt = 0;

        // Write your code
        for (long i = 1; i <= limit; i++){
            if (isPrime(i)){
                cnt++;
            }
        }

        // Print the results
        System.out.println("\n" + cnt);
        scanner.close();
    }

    private static boolean isPrime(long num){
        if (num < 2){
            return false;
        }

        for (long i = 2; i * i <= num; i++){
            if (num % i == 0){
                return false;
            }
        }
        return true;
    }

}