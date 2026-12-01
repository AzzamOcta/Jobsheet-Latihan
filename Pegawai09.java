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

    static int cariJamTerbanyak(int[][] dataPegawai) {
        int terbanyak = 0;

        if (dataPegawai > )
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pegawai;

        System.out.print("Masukkan jumlah pegawai: ");
        pegawai = sc.nextInt();
        sc.nextLine();
        
        String[] nama = new String[pegawai];
        int[][] dataPegawai = new int[pegawai][5];
        
        for (int i = 0; i < dataPegawai.length; i++) {   
            int totalJam = 0;
            System.out.print("Nama pegawai: ");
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

                    cariJamTerbanyak(dataPegawai);

                } while (dataPegawai[i][j] > 12 || dataPegawai[i][j] < 0);
            }
            System.out.println(totalJam);
            System.out.println(tentukanStatusLembur(totalJam));
            
        }
    }
}
