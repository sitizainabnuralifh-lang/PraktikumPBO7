package praktikumpbo7;

public class Soal2 {
    
    int hitungKeliling(int panjang, int lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Soal2 hitung = new Soal2();

        int panjang = 10;
        int lebar = 5;

        int keliling = hitung.hitungKeliling(panjang, lebar);

        System.out.println("Panjang: " + panjang);
        System.out.println("Lebar: " + lebar);
        System.out.println("Keliling: " + keliling);
    }
}
