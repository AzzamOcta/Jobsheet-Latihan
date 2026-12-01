import java.util.Scanner;

public class Pegawai09 {

    static String tentukanStatusLembur(int total) {
        String status;

        if (total > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }

        return status;
    }

    static int cariJamTerbanyak(int[] dataPegawai) {
        int terbanyak = dataPegawai[0];

        for (int i = 0; i < dataPegawai.length; i++) {
            if (dataPegawai[i] > terbanyak) {
                terbanyak = dataPegawai[i];
            }
        }
        return terbanyak;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pegawai;
        int maxJam = -1;
        int tertinggi = 0;

        System.out.print("Masukkan jumlah pegawai: ");
        pegawai = sc.nextInt();
        sc.nextLine();
        
        String[] nama = new String[pegawai];
        int[][] dataPegawai = new int[pegawai][5];
        
        for (int i = 0; i < dataPegawai.length; i++) {   
            int totalJam = 0;
            int jamTerbanyak;
            System.out.print("\nNama pegawai: ");
            nama[i] = sc.nextLine();
            
            for (int j = 0; j < dataPegawai[i].length; j++) {
                do {
                    System.out.print("Masukkan jam hari ke-" + (j + 1) + ": ");
                    dataPegawai[i][j] = sc.nextInt();
                    sc.nextLine();

                    if (dataPegawai[i][j] > 12 || dataPegawai[i][j] < 0) {
                        System.out.println("Jam tidak valid, ulaingi! (0-12)");
                    } else {
                        totalJam += dataPegawai[i][j];
                    }

                    
                } while (dataPegawai[i][j] > 12 || dataPegawai[i][j] < 0);
            }
            jamTerbanyak = cariJamTerbanyak(dataPegawai[i]);
            
            System.out.println("Rekap Pegawai " + nama[i]);
            System.out.println("Total jam kerja: " + totalJam);
            System.out.println("Status: " + tentukanStatusLembur(totalJam));
            System.out.println("Jam terbanyak: " + jamTerbanyak);
        }

        System.out.println("==== Rekap Total Jam Kerja per Hari ====");

        for (int i = 0; i < dataPegawai[0].length; i++) {
            int jamPerHari = 0;

            for (int j = 0; j < dataPegawai.length; j++) {
                jamPerHari += dataPegawai[j][i];
                
            }
            System.out.println("hari ke-" + (i + 1) + ": " + jamPerHari);

            if (jamPerHari > maxJam) {
                maxJam = jamPerHari;
                tertinggi = i + 1;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi adalah hari ke-" + tertinggi);
    }
}
