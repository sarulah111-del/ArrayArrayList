package tugas;

import java.util.ArrayList;

public class KelasKuliah {
    private ArrayList<Mahasiswa> daftarMahasiswa = new ArrayList<>();

    // Menambah satu mahasiswa ke daftar
    public void tambahMahasiswa(Mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
    }

    // Menampilkan seluruh mahasiswa
    public void tampilkanSemua() {
        System.out.println("============================================================");
        System.out.println("               DAFTAR MAHASISWA");
        System.out.println("============================================================");
        for (int i = 0; i < daftarMahasiswa.size(); i++) {
            System.out.println((i + 1) + ". " + daftarMahasiswa.get(i).info());
        }
        System.out.println("============================================================");
        System.out.println("Total mahasiswa: " + daftarMahasiswa.size());
    }

    // Menghitung rata-rata nilai
    public double hitungRataRata() {
        if (daftarMahasiswa.isEmpty()) return 0;
        double total = 0;
        for (Mahasiswa mhs : daftarMahasiswa) {
            total += mhs.getNilai();
        }
        return total / daftarMahasiswa.size();
    }

    // Menghitung jumlah mahasiswa yang lulus
    public int jumlahLulus() {
        int lulus = 0;
        for (Mahasiswa mhs : daftarMahasiswa) {
            if (mhs.lulus()) lulus++;
        }
        return lulus;
    }

    // Getter jumlah mahasiswa
    public int jumlahMahasiswa() {
        return daftarMahasiswa.size();
    }
}
