import java.util.Scanner;

public class GajiKaryawan07modifikasi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int gajiPokok;
        double bonus, totGaji;
        double tunjTrans = 600000;
        double tunjMkn = 400000;

        System.out.print("Masukkan gaji pokok: ");
        gajiPokok = sc.nextInt();

        bonus = 0.05 * gajiPokok;
        totGaji = gajiPokok + tunjTrans + tunjMkn + bonus - (0.1 * gajiPokok);

        System.out.println("Bonus Bulanan anda adalah Rp. " + bonus);
        System.out.println("Gaji yang diterima anda adalah Rp. " + totGaji);

        sc.close();
    }
}
