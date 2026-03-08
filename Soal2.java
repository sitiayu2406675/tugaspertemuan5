package latihan.pert.pkg5;

import java.util.Scanner;

public class Soal2 {
    
    static int jmlGanjil (int awal, int akhir) {
        int jumlah = 0;
        
        for (int i = awal; i <= akhir; i++) {
            if (i % 2 != 0) {
                jumlah++;
            }
        }
        
        return jumlah;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan batas awal: ");
        int batasAwal = input.nextInt();
        System.out.print("Masukan batas akhir: ");
        int batasAkhir = input.nextInt();
        
        int hasil = jmlGanjil(batasAwal, batasAkhir);
        
        System.out.println("Jumlah bilangan ganjil = " + hasil);
    }
}
