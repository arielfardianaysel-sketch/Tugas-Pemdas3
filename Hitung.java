package PEMDAS.latihanOOP;

import java.util.Scanner;
public class Hitung {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);

        //Segitiga
        System.out.println("------------ SEGITIGA SIKU-SIKU ------------\n");
        System.out.printf("%-30s = ", "Masukkan Sisi Miring Segitiga");
        int miring = user.nextInt();
        System.out.printf("%-30s = ", "Masukkan Alas Segitiga");
        int alas = user.nextInt();
        System.out.printf("%-30s = ", "Masukkan Tinggi Segitiga");
        int tinggi = user.nextInt();
        Segitiga mysegitiga = new Segitiga();
        mysegitiga.SetAlas(alas);
        mysegitiga.SetTinggi(tinggi);
        mysegitiga.SetPanjang(miring);

        System.out.printf("\n%-25s = %d\n", "Alas Segitiga", mysegitiga.GetAlas());
        System.out.printf("%-25s = %d\n", "Tinggi Segitiga", mysegitiga.GetTinggi());
        System.out.printf("%-25s = %d\n", "Sisi Miring Segitiga", mysegitiga.GetPanjang());
        System.out.printf("%-25s = %.2f\n", "Luas Segitiga", mysegitiga.HitungLuas());
        System.out.printf("%-25s = %d\n", "Keliling Segitiga", mysegitiga.HitungKeliling());

        //Persegi
        System.out.println("\n------------------ PERSEGI ------------------\n");
        System.out.printf("%-22s = ", "Masukkan Sisi Persegi");
        int sisi = user.nextInt();
        Persegi mypersegi = new Persegi();
        mypersegi.SetPersegi(sisi);

        System.out.printf("\n%-22s = %d\n", "Sisi Persegi", mypersegi.GetPersegi());
        System.out.printf("%-22s = %d\n", "Luas Persegi", mypersegi.HitungLuas());
        System.out.printf("%-22s = %d\n", "Keliling Persegi", mypersegi.KelilingKeliling());

        //Lingkaran
        System.out.println("\n----------------- LINGKARAN -----------------\n");
        System.out.printf("%-30s = ", "Masukkan Jari-Jari Lingkaran");
        double jari2 = user.nextInt();
        Lingkaran mylingkaran = new Lingkaran();
        mylingkaran.SetLingkaran(jari2);

        System.out.printf("\n%-30s = %.2f\n", "Jari-Jari Lingkaran", mylingkaran.GetLingkaran());
        System.out.printf("%-30s = %.2f\n", "Keliling Lingkaran", mylingkaran.HitungKeliling());
        System.out.printf("%-30s = %.2f\n", "Luas Lingkaran", mylingkaran.HitungLuas());
    }
}
