package belajarJava;

import java.util.Scanner;

public class OperatorAritmatika {
    public static void main(String[] args) {
        
        int angka1, angka2, hasil;
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Input angka-1: ");
        angka1 = input.nextInt();
        
        System.out.print("Input angka-2: ");
        angka2 = input.nextInt();
        
        // PENJUMLAHAN
        hasil = angka1 + angka2;
        System.out.println("Hasil = " + hasil);
        
        
        System.out.print("Input angka-1: ");
        angka1 = input.nextInt();
        
        System.out.print("Input angka-2: ");
        angka2 = input.nextInt();
        
        // PENGURANGAN
        hasil = angka1 - angka2;
        System.out.println("Hasil = " + hasil);
        
        System.out.print("Input angka-1: ");
        angka1 = input.nextInt();
        
        System.out.print("Input angka-2: ");
        angka2 = input.nextInt();
        
        // PERKALIAN
        hasil = angka1 * angka2;
        System.out.println("Hasil = " + hasil);
        
        System.out.print("Input angka-1: ");
        angka1 = input.nextInt();
        
        System.out.print("Input angka-2: ");
        angka2 = input.nextInt();
        
        // PEMBAGIAN
        hasil = angka1 / angka2;
        System.out.println("Hasil = " + hasil);
        
        System.out.print("Input angka-1: ");
        angka1 = input.nextInt();
        
        System.out.print("Input angka-2: ");
        angka2 = input.nextInt();
        
        // HASIL BAGI
        hasil = angka1 % angka2;
        System.out.println("Hasil = " + hasil);
    }
}
