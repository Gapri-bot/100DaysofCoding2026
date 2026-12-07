import java.util.Scanner;

public class Days97 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        int hasil = faktorial(angka);

        System.out.println("Hasil faktorial: " + hasil);

        input.close();
    }

    static int faktorial(int n) {
        if (n <= 1) {
            return 1;
        }

        return n * faktorial(n - 1);
    }
}
