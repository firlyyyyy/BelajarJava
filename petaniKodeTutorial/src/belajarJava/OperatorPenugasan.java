package belajarJava;

public class OperatorPenugasan {
    public static void main(String[] args) {
        
        int a, b;
        
        // PENGISIAN NILAI
        a = 5;
        b = 10;
        
        // PENAMBAHAN
        b += a;
        // sekarang b = 15
        System.out.println("Penambahan = " + b);
        
        // PENGURANGAN
        b -= a;
        // sekarang b = 10 (karena 15-5)
        System.out.println("Pengurangan = " + b);
        
        // PERKALIAN
        b *= a;
        System.out.println("Perkalian = " + b);
        
        // PEMBAGIAN
        b /= a;
        System.out.println("Pembagian = " + b);
        
        // SISA BAGI
        b %= a;
        System.out.println("Hasil bagi = " + b);
    }
}
