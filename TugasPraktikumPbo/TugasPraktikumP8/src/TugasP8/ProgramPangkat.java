package TugasP8;


import java.util.Scanner;

class Pangkat {
    int hitung(int angka, int pangkat) {
        int hasil = 1;

        for (int i = 1; i <= pangkat; i++) {
            hasil *= angka;
        }

        return hasil;
    }
}

public class ProgramPangkat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Pangkat p = new Pangkat();

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        System.out.print("Masukkan pangkat: ");
        int pangkat = input.nextInt();

        if (pangkat < 0) {
            System.out.println("Pangkat harus bilangan nonnegatif.");
        } else {
            System.out.println("Hasil = " + p.hitung(angka, pangkat));
        }
    }
}
