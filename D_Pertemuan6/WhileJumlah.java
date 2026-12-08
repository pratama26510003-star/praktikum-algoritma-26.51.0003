import java.util.Scanner;

public class WhileJumlah {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int angka, total = 0, jumlahData = 0;
        System.out.print("Masukkan angka (0 untuk berhenti): ");
        angka = sc.nextInt();
        while (angka != 0) {
            total += angka;
            jumlahData++;
            System.out.print("Masukkan angka (0 untuk berhenti): ");
            angka = sc.nextInt();
        }
        System.out.println("Jumlah data : " + jumlahData);
        System.out.println("Total       : " + total);
        sc.close();
    }
}