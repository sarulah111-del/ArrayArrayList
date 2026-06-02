package tugas;

public class Mahasiswa {
    private String nama;
    private String npm;
    private double nilai;

    public Mahasiswa(String nama, String npm, double nilai) {
        this.nama  = nama;
        this.npm   = npm;
        this.nilai = nilai;
    }

    public String getNama()  { return nama; }
    public String getNpm()   { return npm; }
    public double getNilai() { return nilai; }

    // Lulus jika nilai >= 60
    public boolean lulus() {
        return nilai >= 60;
    }

    public String info() {
        String status = lulus() ? "Lulus" : "Tidak Lulus";
        return String.format("%-20s | NPM: %s | Nilai: %5.1f | %s",
                nama, npm, nilai, status);
    }
}
