import java.util.Scanner;

public class Days96 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi persegi: ");
        double sisi = input.nextDouble();

        double luas = hitungLuas(sisi);

        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Panjang sisi : " + sisi);
        System.out.println("Luas persegi : " + luas);

        input.close();
    }

    static double hitungLuas(double sisi) {
        return sisi * sisi;
    }
}
