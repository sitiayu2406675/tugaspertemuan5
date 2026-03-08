package latihan.pert.pkg5;

import java.util.Scanner;

public class Soal3 {
    
    static void hitungFaktorial(int n) {
        int hasil = 1;
        
        System.out.print(n + "!=");
        
        for (int i = n; i >= 1; i--) {
            hasil = hasil * i;
            
            System.out.print(i);
            
            if (i > 1) {
                System.out.print("*");
            }
        }
        
        System.out.println("=" + hasil);
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan nilai n: ");
        int n = input.nextInt();
        
        hitungFaktorial(n);
    }
    
}
