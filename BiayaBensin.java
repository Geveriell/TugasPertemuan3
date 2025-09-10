import java.util.Scanner;

public class BiayaBensin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jarak perjalanan (km): ");
        double jarak = sc.nextDouble();

        double bensinPerKm = 0.5;
        double hargaBensin = 10000;

        double totalLiter = jarak * bensinPerKm;
        double totalBiaya = totalLiter * hargaBensin;

        System.out.println("Total bensin yang dibutuhkan: " + totalLiter + " liter");
        System.out.println("Total biaya bensin: Rp. " + totalBiaya);

        sc.close();
    }
}
