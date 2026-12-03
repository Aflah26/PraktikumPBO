package TugasP8;


import java.util.Scanner;

class RataRata {
    double[] nilai;

    
    RataRata(double[] nilai) {
        this.nilai = nilai;
    }

    
    double hitungRataRata() {
        double total = 0;

        for (int i = 0; i < nilai.length; i++) {
            total += nilai[i];
        }

        return total / nilai.length;
    }
}

public class ProgramRataRata {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah nilai: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nilai harus lebih dari 0.");
            return;
        }

        double[] data = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            data[i] = input.nextDouble();
        }

        RataRata r = new RataRata(data);

        System.out.println("Rata-rata = " + r.hitungRataRata());
    }
}
