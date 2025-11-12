import java.util.Scanner;

public class DataSurvei27 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahResponden = 10;
        int jumlahPertanyaan = 6;
        int[][] hasilSurvei = new int[jumlahResponden][jumlahPertanyaan];

        for (int i = 0; i < jumlahResponden; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < jumlahPertanyaan; j++) {
                System.out.print("  Nilai pertanyaan ke-" + (j + 1) + " (1-5): ");
                hasilSurvei[i][j] = input.nextInt();
            }
            System.out.println();
        }

        System.out.println("\n=== DATA HASIL SURVEI ===");
        for (int i = 0; i < jumlahResponden; i++) {
            System.out.print("Responden " + (i + 1) + ": ");
            for (int j = 0; j < jumlahPertanyaan; j++) {
                System.out.print(hasilSurvei[i][j] + " ");
            }
            System.out.println();
        }

        input.close();
    }
}

