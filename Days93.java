import java.util.Scanner;

public class Days93 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan prodi: ");
        String prodi = input.nextLine();

        cetakData(nama, prodi);

        input.close();
    }

    static void cetakData(String nama, String prodi) {
        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("Nama: " + nama);
        System.out.println("Prodi: " + prodi);
    }
}
