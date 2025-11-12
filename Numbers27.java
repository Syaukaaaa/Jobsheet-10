import java.util.Arrays;
public class Numbers27 {
    public static void main(String[] args) {
        // Deklarasi dan instansiasi array 2 dimensi dengan panjang baris berbeda
        int[][] myNumbers = new int[3][]; // 3 baris

        // Setiap baris punya jumlah kolom berbeda
        myNumbers[0] = new int[5]; // baris pertama: 5 kolom
        myNumbers[1] = new int[3]; // baris kedua: 3 kolom
        myNumbers[2] = new int[1]; // baris ketiga: 1 kolom

        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }
       for (int i = 0; i < myNumbers.length; i++) {
            System.out.println("Panjang baris ke-" + (i + 1) + ": " + myNumbers[i].length);
        }
            System.out.println();
     }
}

