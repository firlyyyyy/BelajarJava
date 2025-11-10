package belajarJava;

public class OperatorLogika {
    public static void main(String[] args) {
        
        boolean a = true;
        boolean b = false;
        boolean c;
        
        // KOJUNGSI (DAN)
        c = a && b;
        System.out.println("true && false = " + c);
        
        // DISJUNGSI (ATAU)
        c = a || b;
        System.out.println("true || false = " + c);
        
        // NEGASI (BUKAN)
        System.out.println("Negasi, !true = " + !a);
    }
}
