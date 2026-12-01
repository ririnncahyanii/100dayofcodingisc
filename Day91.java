import java.util.Scanner;

public class Day91 {

    static int penjumlahan(int a, int b) {
        int hasil = a + b;
        return hasil;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int angka1 = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int angka2 = input.nextInt();

        int total = penjumlahan(angka1, angka2);

        System.out.println("Hasil penjumlahan: " + total);

      
    }
}
