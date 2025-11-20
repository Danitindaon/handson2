public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow!

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // ===========================
        // 3 SKENARIO TAMBAHAN (TODO)
        // ===========================

        // Kasus 3: Konversi mata uang (presisi hilang)
        System.out.println("\n3. Konversi Mata Uang:");
        double rupiah = 15000.75; // 15 ribu koma
        float dollar = (float) rupiah / 15500; // nilai presisi kecil

        System.out.println("Nilai rupiah asli (double): " + rupiah);
        System.out.println("Setelah dikonversi ke float (USD): " + dollar);

        // Kasus 4: Pengukuran jarak GPS (presisi penting)
        System.out.println("\n4. Pengukuran Jarak GPS:");
        double gpsDistance = 123.4567890123; // sangat presisi
        float gpsFloat = (float) gpsDistance; // presisi banyak hilang

        System.out.println("Jarak asli (double): " + gpsDistance);
        System.out.println("Jarak setelah casting ke float: " + gpsFloat);

        // Kasus 5: Perhitungan waktu milidetik
        System.out.println("\n5. Perhitungan Waktu (milidetik):");
        long waktuMillis = 9_876_543_210L; // besar
        int waktuInt = (int) waktuMillis; // overflow

        System.out.println("Waktu asli (long): " + waktuMillis);
        System.out.println("Waktu setelah casting ke int: " + waktuInt);
    }
}
