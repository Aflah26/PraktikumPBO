package TugasP7;

class Civitas {

    String fakultas = "Fakultas Teknik";

    void tampilkan() {
        System.out.println("Civitas Akademika " + fakultas);
    }
}

class DataDosen extends Civitas {

    void tampilkanDataDosen() {
        System.out.println("Saya adalah Dosen");
    }
}

class DataMhs extends Civitas {

    void tampilkanDataMhs() {
        System.out.println("Saya adalah Mahasiswa");
    }
}

class Staff extends Civitas {

    void tampilkanStaff() {
        System.out.println("Saya adalah Staff");
    }
}

public class CivitasAkademika {

    public static void main(String[] args) {

        DataDosen dosen = new DataDosen();
        DataMhs mahasiswa = new DataMhs();
        Staff staff = new Staff();

        System.out.println(" DATA CIVITAS AKADEMIKA ");

        dosen.tampilkanDataDosen();
        dosen.tampilkan();

        System.out.println();

        mahasiswa.tampilkanDataMhs();
        mahasiswa.tampilkan();

        System.out.println();

        staff.tampilkanStaff();
        staff.tampilkan();
    }
}
