package kalkulatorsederhana;

import java.util.Scanner;

public class KalkulatorSederhana {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        char choice;
        
        do {
            System.out.print("Masukkan angka pertama: ");
            double angkaPertama = input.nextDouble();
            
            System.out.print("Masukkan angka kedua: ");
            double angkaKedua = input.nextDouble();
            
            System.out.print("Pilih operasi (+, -, *, /): ");
            char operasi = input.next().charAt(0);
            
            double result = 0;
            boolean validasiOperasi = true;
            
            switch (operasi) {
                case '+':
                    result = angkaPertama + angkaKedua;
                    break;
                case '-':
                    result = angkaPertama - angkaKedua;
                    break;
                case '*':
                    result = angkaPertama * angkaKedua;
                    break;
                case '/':
                    if (angkaKedua != 0) {
                        result = angkaPertama / angkaKedua;
                    } else {
                        System.out.println("Error: Pembagian dengan nol tidak bisa.");
                        validasiOperasi = false;
                    }
                    break;
                default:
                    System.out.println("Operasi tidak valid.");
                    validasiOperasi = false;
            }
            
            // MENAMPILKAN HASIL JIKA OPERASI VALID
            if (validasiOperasi) {
                System.out.println("Hasil: " + result);
            }
            
            System.out.println("Apakah anda ingin menghitung lagi? (y/n)");
            choice = input.next().charAt(0);
            
        } while (choice == 'y' || choice == 'Y');
        
        System.out.println("Terima kasih.");
        input.close();
    }
    
}
