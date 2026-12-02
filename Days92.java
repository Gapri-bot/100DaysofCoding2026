import java.util.Scanner;

public class Days92 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka desimal: ");
        double angka = input.nextDouble();

        double atas = Math.ceil(angka);
        double bawah = Math.floor(angka);
        long terdekat = Math.round(angka);

        System.out.println("\n=== HASIL PEMBULATAN ===");
        System.out.println("Ceil  : " + atas);
        System.out.println("Floor : " + bawah);
        System.out.println("Round : " + terdekat);

        input.close();
    }
}
