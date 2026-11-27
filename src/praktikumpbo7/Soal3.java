package praktikumpbo7;

import java.util.Scanner;

public class Soal3 {

    int hitungTanggal(int bulan, int tanggal) {
        return bulan * 100 + tanggal;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Soal3 program = new Soal3();

        System.out.print("Masukkan bulan lahir: ");
        int bulan = input.nextInt();

        System.out.print("Masukkan tanggal lahir: ");
        int tanggal = input.nextInt();

        int hasil = program.hitungTanggal(bulan, tanggal);

        System.out.println("Hasil: " + hasil);
    }
}