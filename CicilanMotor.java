import java.util.Scanner;

public class CicilanMotor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga motor (x): ");
        double harga = sc.nextDouble();

        System.out.print("Masukkan uang muka (y): ");
        double uangMuka = sc.nextDouble();

        System.out.print("Masukkan lama cicilan (z bulan): ");
        int bulan = sc.nextInt();

        double sisaHutang = harga - uangMuka;
        double bunga = 0.01 * sisaHutang;
        double cicilanPerBulan = (sisaHutang / bulan) + bunga;

        System.out.println("Jumlah cicilan per bulan: Rp. " + cicilanPerBulan);

        sc.close();
    }
}
