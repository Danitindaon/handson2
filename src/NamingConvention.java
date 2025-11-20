public class NamingConvention {
    public static void main(String[] args) {
        // Buatlah variabel dengan nama yang mengikuti camelCase

        String namaLengkapMahasiswa = "Dani Tindaon";
        String nomorIndukMahasiswa = "2482012";
        double ipkSemesterLalu = 3.75;
        boolean statusAktifKuliah = true;
        String alamatRumah = "Jl. Merdeka No. 25, Medan";
        int jumlahSksDiambil = 20;

        // Tampilkan semua data
        System.out.println("=== DATA MAHASISWA ===");
        System.out.println("Nama Lengkap       : " + namaLengkapMahasiswa);
        System.out.println("NIM                : " + nomorIndukMahasiswa);
        System.out.println("IPK Semester Lalu  : " + ipkSemesterLalu);
        System.out.println("Status Aktif       : " + statusAktifKuliah);
        System.out.println("Alamat Rumah       : " + alamatRumah);
        System.out.println("Jumlah SKS Diambil : " + jumlahSksDiambil);
    }
}
