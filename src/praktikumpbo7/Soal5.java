package praktikumpbo7;

public class Soal5 {
 
    void hitung(int angka) {
        if (angka > 0) {
            System.out.println(angka);
            hitung(angka - 1);
        }
    }

    public static void main(String[] args) {
        Soal5 program = new Soal5();

        program.hitung(5);
    }
}

