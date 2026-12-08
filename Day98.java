import java.util.Scanner;

public class Day98 {

    static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah deret: ");
        int N = input.nextInt();

        System.out.println("Deret Fibonacci:");

        for (int i = 0; i < N; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        
    }
}
