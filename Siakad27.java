import java.util.InputMismatchException;
import java.util.Scanner;

public class Siakad27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahSiswa = 0;
        int jumlahMatkul = 0;

        // Baca jumlah siswa (harus >= 1)
        while (true) {
            try {
                System.out.print("Masukkan jumlah siswa: ");
                jumlahSiswa = sc.nextInt();
                sc.nextLine();
                if (jumlahSiswa <= 0) {
                    System.out.println("Jumlah siswa harus lebih dari 0. Coba lagi.");
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid. Masukkan angka bulat.");
                sc.nextLine(); // buang token salah
            }
        }

        // Baca jumlah mata kuliah (harus >= 1)
        while (true) {
            try {
                System.out.print("Masukkan jumlah mata kuliah: ");
                jumlahMatkul = sc.nextInt();
                sc.nextLine();
                if (jumlahMatkul <= 0) {
                    System.out.println("Jumlah mata kuliah harus lebih dari 0. Coba lagi.");
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid. Masukkan angka bulat.");
                sc.nextLine(); // buang token salah
            }
        }

        int[][] nilai = new int[jumlahSiswa][jumlahMatkul];

        // Input nilai setiap siswa untuk setiap mata kuliah4
        for (int i = 0; i < jumlahSiswa; i++) {
            System.out.println("\nInput nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;
            for (int j = 0; j < jumlahMatkul; j++) {
                while (true) {
                    try {
                        System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                        nilai[i][j] = sc.nextInt();
                        sc.nextLine();
                        // (Opsional) validasi rentang nilai 0-100
                        // if (nilai[i][j] < 0 || nilai[i][j] > 100) {
                        //     System.out.println("Nilai harus antara 0 - 100. Coba lagi.");
                        //     continue;
                        // }
                        totalPerSiswa += nilai[i][j];
                        break;
                    } catch (InputMismatchException e) {
                        System.out.println("Input tidak valid. Masukkan angka untuk nilai.");
                        sc.nextLine(); // buang token salah
                    }
                }
            }
            System.out.println("Nilai rata-rata mahasiswa ke-" + (i + 1) + ": " + (totalPerSiswa / jumlahMatkul));
        }

        // Hitung dan tampilkan rata-rata setiap mata kuliah
        System.out.println("\n==============================");
        System.out.println("Rata-rata Nilai setiap Mata Kuliah:");
        for (int j = 0; j < jumlahMatkul; j++) {
            double totalPerMatkul = 0;
            for (int i = 0; i < jumlahSiswa; i++) {
                totalPerMatkul += nilai[i][j];
            }
            System.out.println("Mata Kuliah " + (j + 1) + ": " + (totalPerMatkul / jumlahSiswa));
        }

        sc.close();
    }
}
