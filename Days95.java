import java.util.Scanner;

public class Days95 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = input.nextDouble();

        double tambah = penjumlahan(angka1, angka2);
        double kurang = pengurangan(angka1, angka2);
        double kali = perkalian(angka1, angka2);

        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Penjumlahan : " + tambah);
        System.out.println("Pengurangan : " + kurang);
        System.out.println("Perkalian   : " + kali);

        if (angka2 != 0) {
            double bagi = pembagian(angka1, angka2);
            System.out.println("Pembagian   : " + bagi);
        } else {
            System.out.println("Pembagian   : Tidak bisa dibagi dengan nol!");
        }

        input.close();
    }

    static double penjumlahan(double a, double b) {
        return a + b;
    }

    static double pengurangan(double a, double b) {
        return a - b;
    }

    static double perkalian(double a, double b) {
        return a * b;
    }

    static double pembagian(double a, double b) {
        return a / b;
    }
}
