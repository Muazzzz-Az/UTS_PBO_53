package jawaban1;

public class Karyawan {
    private String id;
    private String nama;
    private String posisi;
    private double gaji;
    private String divisi;
    private String tanggalBergabung;

    public Karyawan(String id, String nama, String posisi, double gaji, String divisi, String tanggalBergabung) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.gaji = gaji;
        this.divisi = divisi;
        this.tanggalBergabung = tanggalBergabung;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getPosisi() { return posisi; }
    public double getGaji() { return gaji; }
    public String getDivisi() { return divisi; }
    public String getTanggalBergabung() { return tanggalBergabung; }

    public void setPosisi(String posisi) { this.posisi = posisi; }
    public void setGaji(double gaji) { this.gaji = gaji; }
    public void setDivisi(String divisi) { this.divisi = divisi; }


    @Override
    public String toString() {
        return String.format("ID: %-6s | Nama: %-20s | Posisi: %-15s | Divisi: %-12s | Gaji: Rp%,.0f | Bergabung: %s",
                id, nama, posisi, divisi, gaji, tanggalBergabung);
    }
}
