import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        // Operasi matematika
        double penjumlahan = angka1 + angka2;
        double pengurangan = angka1 - angka2;
        double perkalian = angka1 * angka2;

        // Pembagian dengan pengecekan nol
        String pembagian;
        if (angka2 != 0) {
            pembagian = String.valueOf(angka1 / angka2);
        } else {
            pembagian = "Tidak dapat membagi dengan nol!";
        }

        // Modulus
        String modulus;
        if (angka2 != 0) {
            modulus = String.valueOf(angka1 % angka2);
        } else {
            modulus = "Tidak dapat menghitung modulus dengan nol!";
        }

        // Tampilkan hasil
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Penjumlahan : " + penjumlahan);
        System.out.println("Pengurangan : " + pengurangan);
        System.out.println("Perkalian   : " + perkalian);
        System.out.println("Pembagian   : " + pembagian);
        System.out.println("Modulus     : " + modulus);

        scanner.close();
    }
}
