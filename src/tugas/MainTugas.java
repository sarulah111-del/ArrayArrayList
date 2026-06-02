// Nama : [Nama Anda]
// NPM  : [NPM Anda]

package tugas;

public class MainTugas {
    public static void main(String[] args) {

        // =============================================
        // Array mata kuliah (ukuran tetap - poin 4)
        // =============================================
        String[] mataKuliah = {
            "Pemrograman Berbasis Objek 1",
            "Struktur Data",
            "Basis Data"
        };

        System.out.println("========================================");
        System.out.println("       SISTEM PENGELOLAAN NILAI");
        System.out.println("========================================");
        System.out.println("Daftar Mata Kuliah:");
        for (int i = 0; i < mataKuliah.length; i++) {
            System.out.println("  " + (i + 1) + ". " + mataKuliah[i]);
        }
        System.out.println();

        // =============================================
        // Membuat objek KelasKuliah
        // =============================================
        KelasKuliah kelas = new KelasKuliah();

        // Tambah minimal 5 mahasiswa
        kelas.tambahMahasiswa(new Mahasiswa("Andi Pratama",    "2201010001", 85.0));
        kelas.tambahMahasiswa(new Mahasiswa("Budi Santoso",    "2201010002", 55.0));
        kelas.tambahMahasiswa(new Mahasiswa("Citra Dewi",      "2201010003", 92.5));
        kelas.tambahMahasiswa(new Mahasiswa("Dian Rahayu",     "2201010004", 47.0));
        kelas.tambahMahasiswa(new Mahasiswa("Eko Wicaksono",   "2201010005", 78.0));

        // Tampilkan seluruh mahasiswa
        kelas.tampilkanSemua();
        System.out.println();

        // Tampilkan rata-rata dan jumlah lulus (poin 5)
        System.out.printf("Rata-rata nilai  : %.2f%n", kelas.hitungRataRata());
        System.out.println("Jumlah lulus     : " + kelas.jumlahLulus() +
                           " dari " + kelas.jumlahMahasiswa() + " mahasiswa");
        System.out.println();

        // =============================================
        // Tambah 1 mahasiswa baru, tampilkan ulang (poin 6)
        // =============================================
        System.out.println(">>> Menambah mahasiswa baru...");
        kelas.tambahMahasiswa(new Mahasiswa("Fitri Handayani", "2201010006", 63.5));

        System.out.println("Jumlah data terbaru: " + kelas.jumlahMahasiswa() + " mahasiswa");
        System.out.println();
        kelas.tampilkanSemua();
        System.out.println();
        System.out.printf("Rata-rata nilai (terbaru): %.2f%n", kelas.hitungRataRata());
        System.out.println("Jumlah lulus (terbaru)  : " + kelas.jumlahLulus() +
                           " dari " + kelas.jumlahMahasiswa() + " mahasiswa");
    }
}
