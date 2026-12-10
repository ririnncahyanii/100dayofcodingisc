
import java.util.Scanner;

public class Day100 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah hari: ");
        int N = input.nextInt();

        if (N == 100) {
            System.out.println("SELAMAT!");
            System.out.println("KAMU TELAH MENYELESAIKAN 100 DAYS OF CODING! Seratus hari bukan akhir, tetapi awal perjalananmu sebagai programmer. Teruslah belajar, teruslah berkarya, dan jangan pernah berhenti membuat kode!");
        } else {
            int sisa = 100 - N;
            System.out.println("TETAP SEMANGAT! TINGGAL " + sisa + " HARI LAGI.");
        }

        
    }
}
