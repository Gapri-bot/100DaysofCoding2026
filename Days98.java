import java.util.Scanner;

public class Days98 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah deret Fibonacci: ");
        int n = input.nextInt();

        System.out.println("\n=== DERET FIBONACCI ===");

        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        input.close();
    }

    static int fibonacci(int n) {
        if (n <= 2) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
