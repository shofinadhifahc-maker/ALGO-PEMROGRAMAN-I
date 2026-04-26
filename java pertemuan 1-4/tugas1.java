import java.util.Scanner;

public class tugas1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // S1 : input
        System.out.print("masukkan tahun lahir anda: ");
        int tahunLahir = input.nextInt();

        // P1 : proses
        int tahunSekarang = 2026;
        int umur =  tahunSekarang - tahunLahir;

        // S2 : menampilkan informasi
        System.out.println("umur anda sekarang adalah: " + umur + "tahun");
    }
}