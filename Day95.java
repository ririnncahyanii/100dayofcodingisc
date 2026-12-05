import java.util.Scanner;

public class Day95 {

    static double tambah(double a, double b) {
        return a + b;
    }

    static double kurang(double a, double b) {
        return a - b;
    }

    static double kali(double a, double b) {
        return a * b;
    }

    static double bagi(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        double a = input.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double b = input.nextDouble();

        System.out.println("Penjumlahan: " + tambah(a, b));
        System.out.println("Pengurangan: " + kurang(a, b));
        System.out.println("Perkalian: " + kali(a, b));

        if (b != 0) {
            System.out.println("Pembagian: " + bagi(a, b));
        } else {
            System.out.println("Pembagian tidak bisa dengan nol");
        }

        
    }
}
