package praktikumpbo7;

public class Kelas6 {
    public static void main(String[] args) {

        Dosen dosen = new Dosen();
        dosen.nama = "Budi";
        dosen.status = "Dosen";
        
        Mahasiswa mahasiswa = new Mahasiswa();
        mahasiswa.nama = "Siti";
        mahasiswa.status = "Mahasiswa";
        
        Staff staff = new Staff();
        staff.nama = "Andi";
        staff.status = "Staff";

        System.out.println("Civitas Akademika Fakultas Teknik");
        System.out.println();

        dosen.tampilkanData();
        System.out.println();

        mahasiswa.tampilkanData();
        System.out.println();

        staff.tampilkanData();
    }
}
