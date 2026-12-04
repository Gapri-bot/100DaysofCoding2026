import java.util.Scanner;

public class Days94 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = input.nextInt();

        System.out.print("Masukkan asal daerah: ");
        input.nextLine();
        String daerah = input.nextLine();

        cetakData(nama, umur, daerah);

        input.close();
    }

    static void cetakData(String nama, int umur, String daerah) {
        System.out.println("\n=== DATA DIRI ===");
        System.out.println("Nama   : " + nama);
        System.out.println("Umur   : " + umur + " tahun");
        System.out.println("Daerah : " + daerah);
    }
}
