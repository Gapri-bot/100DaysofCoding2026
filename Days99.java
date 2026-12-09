import java.util.Scanner;

public class Days99 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan batas angka: ");
        int n = input.nextInt();

        System.out.println("\n=== DERETAN BILANGAN PRIMA ===");

        for (int angka = 2; angka <= n; angka++) {
            boolean prima = true;

            for (int i = 2; i <= angka / 2; i++) {
                if (angka % i == 0) {
                    prima = false;
                    break;
                }
            }

            if (prima) {
                System.out.print(angka + " ");
            }
        }

        input.close();
    }
}
