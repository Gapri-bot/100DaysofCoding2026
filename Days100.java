import java.util.Scanner;

public class Days100 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("");
        int n = input.nextInt();

        if (n == 100) {
            System.out.println("SELAMAT! KAMU TELAH MENYELESAIKAN 100 DAYS OF CODING! seratus hari bukan akhir, tetapi");
            System.out.println("awal perjalananmu sebagai programmer. Teruslah belajar, teruslah berkarya, dan jangan pernah");
            System.out.println("berhenti membuat kode!");
        } else {
            int sisa = 100 - n;
            System.out.println("TETAP SEMANGAT! TINGGAL " + sisa + " HARI LAGI.");
        }

        input.close();
    }
}
