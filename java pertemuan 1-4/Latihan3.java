import java.util.Scanner;
public class Latihan3 {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    double makan, transport, belanja;
    double total, diskon, bayar;

    System.out.print("Masukkan biaya makan = ");
    makan = input.nextDouble();
    
    System.out.print("Masukkan biaya transport = ");
    transport = input.nextDouble();

    System.out.print("Masukkan biaya belanja = ");
    belanja = input.nextDouble();

    total = makan + transport + belanja;
    diskon = 0.10 * total;
    bayar = total - diskon;

    System.out.println("Total sebelum diskon = " + total);
    System.out.println("Diskon 10% = " + diskon);
    System.out.println("Total setelah diskon = " + bayar);

    input.close();
    }  
}