package TugasP8;


class BarisanAngka {

    void tampilkan(int[] angka) {

        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i]);

            if (i < angka.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
    }

    void ubahAngka(int[] angka) {

        for (int i = 0; i < angka.length; i++) {
            if (i == 0) {
                angka[i] = 6;
            } else {
                angka[i] = angka[i - 1] * 2;
            }
        }
    }
}

public class ProgramBarisan {
    public static void main(String[] args) {

        int[] data = new int[5];

        BarisanAngka b = new BarisanAngka();

        b.ubahAngka(data);

        System.out.println("Barisan angka:");

        b.tampilkan(data);
    }
}
