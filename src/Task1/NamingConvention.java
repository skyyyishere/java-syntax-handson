package Task1;

public class NamingConvention {
    public static void main(String[] args) {
        // Buatlah variabel dengan nama yang mengikuti camelCase
        // untuk data mahasiswa berikut:
        // - nama lengkap mahasiswa
        // - nomor induk mahasiswa
        // - IPK semester lalu
        // - status aktif kuliah
        // - alamat rumah
        // - jumlah SKS yang diambil

        // Contoh:
        String namaLengkapmahasiswa = "Andi Wijaya";
        // Lanjutkan untuk variabel lainnya...

        String namaLengkapMahasiswa = "Sky B Pantouw";
        int nomorIndukMahasiswa = 2481018;
        double ipkSemesterLalu = 3.72;
        boolean isActive = true;
        String alamatRumah = "Jl. Poros Kariango, Makassar";
        int jumlahSks = 22;

        // Tampilkan semua data
        System.out.println("=== DATA MAHASISWA ===");
        System.out.println("Nama Lengkap: " + namaLengkapMahasiswa);
        System.out.println("NIM: " + nomorIndukMahasiswa);
        System.out.println("IPK Semester Lalu: " + ipkSemesterLalu);
        System.out.println("Status Aktif Kuliah: " + (isActive ? "Aktif" : "Tidak Aktif"));
        System.out.println("Alamat Rumah: " + alamatRumah);
        System.out.println("Jumlah SKS Yang Diambil: " + jumlahSks);
        // Lengkapi output di sini
    }
}
