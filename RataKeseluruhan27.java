import java.util.Scanner;
public class RataKeseluruhan27 {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahResponden = 10;
        int jumlahPertanyaan = 6;
        int[][] hasilSurvei = new int[jumlahResponden][jumlahPertanyaan];

        System.out.println("=== INPUT DATA SURVEI UNTUK RATA-RATA KESELURUHAN ===");
        for (int i = 0; i < jumlahResponden; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < jumlahPertanyaan; j++) {
                System.out.print("  Nilai pertanyaan ke-" + (j + 1) + ": ");
                hasilSurvei[i][j] = input.nextInt();
            }
        }

        double totalSemua = 0;
        int jumlahData = jumlahResponden * jumlahPertanyaan;

        for (int i = 0; i < jumlahResponden; i++) {
            for (int j = 0; j < jumlahPertanyaan; j++) {
                totalSemua += hasilSurvei[i][j];
            }
        }

        double rataKeseluruhan = totalSemua / jumlahData;

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.println("Total semua nilai: " + totalSemua);
        System.out.println("Jumlah data: " + jumlahData);
        System.out.println("Rata-rata keseluruhan: " + rataKeseluruhan);

        input.close();
    }
}

