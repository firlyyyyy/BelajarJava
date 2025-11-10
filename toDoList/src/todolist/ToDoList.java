package todolist;

import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList {

    public static void main(String[] args) {
        ArrayList<String> todos = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        
        int choice;
        
        System.out.println("Selamat datang di TODO List sederhana");
        System.out.println("-------------------------------------");
        
        while (true) {
            System.out.println("\nPilih opsi:");
            System.out.println("1. Tambah tugas");
            System.out.println("2. Lihat semua tugas");
            System.out.println("3. Hapus tugas");
            System.out.println("4. Keluar");
            System.out.print("Masukkan pilihan (1-4): ");
            choice = input.nextInt();
            input.nextLine(); // MENGONSUMSI NEW LINE
            
            switch (choice) {
                case 1:
                    // TAMBAH TUGAS
                    System.out.print("Masukkan tugas baru: ");
                    String newTask = input.nextLine();
                    todos.add(newTask);
                    System.out.println("Tugas ditambahkan.");
                    break;
                case 2:
                    // LIHAT SEMUA TUGAS
                    if (todos.isEmpty()) {
                        System.out.println("Tidak ada tugas.");
                    } else {
                        System.out.println("Daftar tugas:");
                        for (int i = 0; i < todos.size(); i++) {
                            System.out.println((i + 1) + ". " + todos.get(i));
                        }
                    }
                    break;
                case 3:
                    // HAPUS TUGAS
                    if (todos.isEmpty()) {
                        System.out.println("Tidak ada tugas untuk dihapus.");
                    } else {
                        System.out.print("Masukkan nomor tugas yang ingin dihapus: ");
                        int index = input.nextInt();
                        if (index > 0 && index <= todos.size()) {
                            todos.remove(index - 1);
                            System.out.println("Tugas dihapus.");
                        } else {
                            System.out.println("Nomor tugas tidak valid.");
                        }
                    }
                    break;
                case 4:
                    // KELUAR
                    System.out.println("Terima kasih sudah menggunakan TODO List.");
                    input.close();
                    return;
                default:
                    System.out.println("Pilihan tidak valid. Coba lagi!");
            }
        }
    }
    
}
