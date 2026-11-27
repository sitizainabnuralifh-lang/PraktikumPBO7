package praktikumpbo7;

public class MahasiswaData {
    String nama;
    String npm;
    String kelas;

    MahasiswaData(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampilkanData() {
        System.out.println("Nama: " + this.nama);
        System.out.println("NPM: " + this.npm);
        System.out.println("Kelas: " + this.kelas);
    }
}
