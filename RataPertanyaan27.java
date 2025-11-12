import java.util.Scanner;
public class RataPertanyaan27 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahResponden = 10;
        int jumlahPertanyaan = 6;
        int[][] hasilSurvei = new int[jumlahResponden][jumlahPertanyaan];

        for (int i = 0; i < jumlahResponden; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < jumlahPertanyaan; j++) {
                System.out.print("  Nilai pertanyaan ke-" + (j + 1) + ": ");
                hasilSurvei[i][j] = input.nextInt();
            }
        }

        for (int j = 0; j < jumlahPertanyaan; j++) {
            double total = 0;
            for (int i = 0; i < jumlahResponden; i++) {
                total += hasilSurvei[i][j];
            }
            double rata = total / jumlahResponden;
            System.out.println("Pertanyaan ke-" + (j + 1) + ": " + rata);
        }

        input.close();
    }
}

