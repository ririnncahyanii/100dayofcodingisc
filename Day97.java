
import java.util.Scanner;

public class Day97 {

    static void hitungMundur(int angka) {

        if (angka == 0) {
            return;
        }

        System.out.println(angka);

        hitungMundur(angka - 1);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        hitungMundur(angka);

      
    }
}
