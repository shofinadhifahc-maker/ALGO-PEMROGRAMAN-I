import java.util.Scanner;
public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double makan, transport, belanja, total;
        double pMakan, pTransport, pBelanja;

        // input
        System.out.print("Masukkan biaya makan: ");
        makan = input.nextDouble();

        System.out.print("Masukkan biaya transport: ");
        transport = input.nextDouble();

        System.out.print("Masukkan biaya belanja: ");
        belanja = input.nextDouble();

        // hitung total
        total = makan + transport + belanja;

        // hitung presentase
        pMakan = (makan / total) * 100;
        pTransport = (transport / total) * 100;
        pBelanja = (belanja / total) * 100;

        // output
        System.out.println("\nTotal pengeluaran: "  + total);
        System.out.println("Persentase Makan: " + pMakan + "%");
        System.out.println("Persentase Transport: " + pTransport + "%");
        System.out.println("Persentase Belanja: " + pBelanja + "%");

        input.close();
    }
}