package praktikumpbo7;

import java.util.Scanner;

public class Soal7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan NPM: ");
        String npm = input.nextLine();

        System.out.print("Masukkan kelas: ");
        String kelas = input.nextLine();

        MahasiswaData mahasiswa = new MahasiswaData(nama, npm, kelas);

        System.out.println();
        System.out.println("Data Mahasiswa");

        mahasiswa.tampilkanData();
    }
}
