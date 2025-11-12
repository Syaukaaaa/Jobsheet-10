import java.util.InputMismatchException;
import java.util.Scanner;

public class BioskopWithScanner27 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] penonton = new String[4][2]; // 4 baris, 2 kolom
        int pilihan;

        while (true) {
            System.out.println("\n=== MENU BIOSKOP ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu (1-3): ");
            pilihan = sc.nextInt();
            sc.nextLine(); // membersihkan buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama: ");
                    String nama = sc.nextLine();

                    while (true) {
                        int baris, kolom;
                        try {
                            System.out.print("Masukkan baris (1-4): ");
                            baris = sc.nextInt();

                            System.out.print("Masukkan kolom (1-2): ");
                            kolom = sc.nextInt();
                            sc.nextLine(); // bersihkan newline
                        } catch (InputMismatchException ime) {
                            System.out.println("Input tidak valid. Masukkan angka untuk baris dan kolom.");
                            sc.nextLine(); // buang token yang salah
                            continue;
                        }

                        // validasi range
                        if (baris < 1 || baris > 4 || kolom < 1 || kolom > 2) {
                            System.out.println("⚠️ Posisi kursi tidak valid! Silakan masukkan kembali.");
                            continue;
                        }

                        // cek apakah kursi sudah ditempati
                        if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("⚠️ Kursi sudah ditempati oleh " + penonton[baris - 1][kolom - 1] + "!");
                            System.out.print("Mau pilih kursi lain? (y = ya / n = batal): ");
                            String jawaban = sc.nextLine();
                            if (jawaban.equalsIgnoreCase("y")) {
                                // ulangi pemilihan kursi
                                continue;
                            } else {
                                // batal: kembali ke menu utama
                                System.out.println("Pembatalan input penonton. Kembali ke menu utama.");
                                break;
                            }
                        } else {
                            // kursi kosong → isi data dan keluar ke menu utama
                            penonton[baris - 1][kolom - 1] = nama;
                            System.out.println("✅ Data penonton berhasil disimpan di baris " + baris + ", kolom " + kolom + "!");
                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n=== Daftar Penonton ===");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            String isi = (penonton[i][j] == null) ? "***" : penonton[i][j];
                            System.out.print(isi + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Terima kasih! Program selesai.");
                    return; // keluar dari program

                default:
                    System.out.println("Pilihan tidak valid!");
            }
            sc.close();
        }
    }
}
