package Tugas1;
import java.util.Scanner;

public class Tugas1B {
    public static void main(String[] args ) {
        Scanner input = new Scanner(System.in) ;
        int a = 0, b  = 1;

        System.out.println("Masukan Batas bawah: ");
        int batasbawah = input.nextInt();

        System.out.println("Masukan Batas atas: ");
        int batasatas = input.nextInt();

        System.out.println("\nDeret fibonacci dari: " + batasbawah + " sampai " + batasatas);

        while (a <= batasatas) {
            if (a >=batasbawah) {
                System.out.println(a + " ");
            }
            int c = a + b;
            a = b;
            a = c;
        }
  }
}
