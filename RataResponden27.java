import java.util.Scanner;
public class RataResponden27 {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahResponden = 10;
        int jumlahPertanyaan = 6;
        int[][] hasilSurvei = new int[jumlahResponden][jumlahPertanyaan];

        System.out.println("=== INPUT DATA SURVEI UNTUK RATA-RATA RESPONDEN ===");
        for (int i = 0; i < jumlahResponden; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < jumlahPertanyaan; j++) {
                System.out.print("  Nilai pertanyaan ke-" + (j + 1) + ": ");
                hasilSurvei[i][j] = input.nextInt();
            }
        }

        System.out.println("\n=== RATA-RATA TIAP RESPONDEN ===");
        for (int i = 0; i < jumlahResponden; i++) {
            double total = 0;
            for (int j = 0; j < jumlahPertanyaan; j++) {
                total += hasilSurvei[i][j];
            }
            double rata = total / jumlahPertanyaan;
            System.out.println("Responden ke-" + (i + 1) + ": " + rata);
        }

        input.close();
    }
}

