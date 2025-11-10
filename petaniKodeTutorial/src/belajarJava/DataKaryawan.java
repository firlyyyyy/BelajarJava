package belajarJava;
    
import java.util.Scanner;

public class DataKaryawan {
    public static void main(String[] args) {
        
        String nama, alamat;
        int usia, gaji;
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("### Pendataan Karyawan PT. Petani Kode ###");
        
        System.out.print("Nama karyawan: ");
        nama = input.nextLine();
        
        System.out.print("Alamat: ");
        alamat = input.nextLine();
        
        System.out.print("Usia: ");
        usia = input.nextInt();
        
        System.out.print("Gaji: ");
        gaji = input.nextInt();
        
        System.out.println("-------------------");
        System.out.println("Nama Karyawan: " + nama);
        System.out.println("Alamat: " + alamat);
        System.out.println("Usia: " + usia + " tahun");
        System.out.println("Gaji: Rp. " + gaji);
    }
}
