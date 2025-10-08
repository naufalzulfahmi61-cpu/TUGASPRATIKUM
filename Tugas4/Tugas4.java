package Tugas4;
import java.util.Scanner;
public class Tugas4 {
    public static void main(String[] args) {
        final String PIN_BENAR = "123456";
        final int MAKS_PERCOBAAN = 3;
        int percobaan = 0;
        Scanner input = new Scanner(System.in);

        while (percobaan < MAKS_PERCOBAAN) {
            System.out.print("Masukkan PIN (6 digit): ");
            String pin = input.nextLine();

            if (!pin.matches("\\d{6}")) {
                System.out.println("Input tidak valid! PIN harus berupa 6 digit angka.\n");
                continue;
            }
            if (pin.equals(PIN_BENAR)) {
                System.out.println("Selamat datang! Transaksi dapat dilanjutkan.");
                input.close();
                return; 
            } else {
                percobaan++;
                int sisa = MAKS_PERCOBAAN - percobaan;

                if (sisa > 0) {
                    System.out.println("PIN salah. Sisa percobaan: " + sisa + "\n");
                } else {
                    System.out.println("Kartu diblokir. Silakan hubungi bank.");
                }
            }
        }

        input.close();
    }
}