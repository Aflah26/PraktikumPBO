package TugasP8;


import java.util.Scanner;

class Faktorial {
    int hitung(int n) {
        int hasil = 1;

        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }

        return hasil;
    }
}

public class ProgramFaktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Faktorial f = new Faktorial();

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        if (angka < 0) {
            System.out.println("Faktorial tidak tersedia untuk bilangan negatif.");
        } else {
            System.out.println("Hasil faktorial = " + f.hitung(angka));
        }
    }
}

