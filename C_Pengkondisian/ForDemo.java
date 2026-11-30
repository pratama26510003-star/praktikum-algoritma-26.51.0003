// package C_Pengkondisian; 

import java.util.Scanner;
public class ForDemo {
public static void main(String[] args) {
// a. Mencetak 0 sampai 4
for (int i = 0; i< 5; i++) {
System.out.print(i + " ");
}
System.out.println();
// b. Hitung mundur 10 sampai 1
for (int i = 10; i> 1; i--) {
System.out.print(i + " ");
}
System.out.println();
// c. Faktorial dan bilangan genap sampai n
Scanner sc = new Scanner(System.in);
System.out.print("Masukkan n: ");
int n = sc.nextInt();
long faktorial = 1;
for (int i = 1; i <= n; i++) {
faktorial *= i;
}
System.out.println(n + "! =  + faktorial");
System.out.print("Bilangan genap 1 s.d." + n + ": ");
for (int i = 2; i <= n; i += 2) {
System.out.print(i + " ");
}
System.out.println();
sc.close();
}
} 
