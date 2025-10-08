package Tugas1;
public class Tugaas1A {
    public static void main(String[] args) {
        
        int a = 0, b = 1;
        System.out.print("Deret Fibonacci (0 - 100): " + a + " ");
        
        while (b <= 100) {
            System.out.print(b + " ");
            int temp = b;
            b = a + b;
            a = temp;
        }
    }
}
