package Task3;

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

        // Kasus 3 : Konversi Mata Uang
        System.out.println("\n3. Konversi Mata Uang:");
        double rupiah = 1_000_000.75;
        double kurs = 15_000.0;
        double dollar = rupiah / kurs;
        int dollarInt = (int) dollar;

        System.out.println("Rupiah: Rp" + rupiah);
        System.out.println("Dollar (double): $" + dollar);
        System.out.println("Dollar (int, pecahan hilang): $" + dollarInt);

        // Kasus 4 : Pengukuran Jarak GPS
        System.out.println("\n4. Pengukuran Jarak GPS:");
        double jarakGPS = 12.987654321;
        float jarakFloat = (float) jarakGPS;

        System.out.println("Jarak asli (double): " + jarakGPS);
        System.out.println("Jarak setelah casting ke float: " + jarakFloat);

        // Kasus 5 : Perhitungan Waktu
        System.out.println("\n5. Perhitungan Waktu:");
        long milidetik = 3_600_000L;
        int detik = (int) (milidetik / 1000);
        byte detikByte = (byte) detik;

        System.out.println("Waktu asli (ms): " + milidetik);
        System.out.println("Waktu dalam detik (int): " + detik);
        System.out.println("Waktu setelah casting ke byte: " + detikByte);

        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:
        // - Konversi mata uang (rupiah ke dollar dengan presisi)
        // - Pengukuran jarak GPS
        // - Perhitungan waktu dengan milidetik
    }
}
