import java.util.Scanner;

public class NilaiMhs09 {

    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double nKuis = 0.35;
        double nUts = 0.15;
        double nUas = 0.3;
        double nTugas = 0.2;
        double nilaiAkhir;

        nilaiAkhir = (kuis * nKuis) + (uts * nUts) + (uas * nUas) + (rataTugas * nTugas);

        return nilaiAkhir;
    }

    static String tentukanStatus(double nilaiAkhir) {
        String status;
        if (nilaiAkhir > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }

        return status;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i = 0;
        int lulus = 0;
        int tdkLulus = 0;
        double kuis, uts, uas, tugas;
        double nilaiAkhir;
        String nama;
        String lanjut;

        do {
            double total = 0;
            double rataTugas;

            System.out.print("Masukkan nama mahasiswa ke-" + (i + 1) + ": ");
            nama = sc.nextLine();

            do {
                System.out.print("Masukkan nilai Kuis: ");
                kuis = sc.nextDouble();
                sc.nextLine();
                if (kuis > 100 || kuis < 0) {
                    System.out.println("Nilai tidak valid, masukkan ulang (0 - 100)");
                }

            } while (kuis > 100 || kuis < 0);

            do {
                System.out.print("Masukkan nilai UTS: ");
                uts = sc.nextDouble();
                if (uts > 100 || uts < 0) {
                    System.out.println("Nilai tidak valid, masukkan ulang (0 - 100)");
                }

            } while (uts > 100 || uts < 0);

            do {
                System.out.print("Masukkan nilai UAS: ");
                uas = sc.nextDouble();
                if (uas > 100 || uas < 0) {
                    System.out.println("Nilai tidak valid, masukkan ulang (0 - 100)");
                }

            } while (uas > 100 || uas < 0);

            for (int j = 0; j < 5; j++) {

                do {
                    System.out.print("Masukkan tugas ke-" + (j + 1) + ": ");
                    tugas = sc.nextDouble();
                    if (tugas > 100 || tugas < 0) {
                        System.out.println("Nilai tidak valid, masukkan ulang (0 - 100)");
                    }

                } while (tugas > 100 || tugas < 0);

                total = total + tugas;
            }

            rataTugas = total / 5;
            
            nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);

            if (tentukanStatus(nilaiAkhir).equalsIgnoreCase("LULUS")) {
                lulus++;
            } else {
                tdkLulus++;
            }

            System.out.println("Mahasiswa ke-" + (i + 1) + ", nama: " + nama);
            System.out.println("Nilai Akhir: " + nilaiAkhir);
            System.out.println("Status: " + tentukanStatus(nilaiAkhir));
            
            System.out.print("Tambah mahasiswa? (y/t): ");
            sc.nextLine();
            lanjut = sc.nextLine();
            
            i++;
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n===== Rekap Keseluruhan Mahasiswa =====");
        System.out.println("Jumlah mahasiswa: " + i);
        System.out.println("Jumlah mahasiswa  lulus: " + lulus);
        System.out.println("Jumlah mahasiswa tidak lulus: " + tdkLulus);

    }
}
