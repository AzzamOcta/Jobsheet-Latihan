import java.util.Scanner;

public class Internet09 {

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }

    static void tentukanStatus(double rata) {
        String status;

        if (rata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }

        System.out.println(status);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] hasilUji = new double[5];
        int jumlahGagal = 0;
        double rata;

        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();

            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        rata = hitungRataRata(hasilUji, jumlahGagal);
        System.out.print("Rata rata kecepatan interner: " + rata + "\nStatus: ");

        tentukanStatus(rata);

    }
}
