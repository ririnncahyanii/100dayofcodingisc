import java.util.Scanner;

public class Day90{

    static void perkenalan(String nama, int umur) {
        System.out.println("Nama saya: " + nama);
        System.out.println("Umur saya: " + umur + " tahun");
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = input.nextInt();

        perkenalan(nama, umur);

      
    }
}
