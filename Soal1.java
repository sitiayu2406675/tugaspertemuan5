package latihan.pert.pkg5;

import java.util.Scanner;

public class Soal1 {
    
    static void deretJumlah(int n) {
        int jumlah = 0;
        
        for (int i = 1; i <= n; i++) {
            jumlah = jumlah + i;
            
            System.out.print(i);
            if (i < n) {
                System.out.print("+");
            }  
        }
        
        System.out.println("=" + jumlah);
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan nilai n: ");
        int n = input.nextInt();
        
        deretJumlah(n);
    }
}