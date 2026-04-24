package jawaban2;

public class Kendaraan {
    private String jenis;   // "Motor", "Mobil", atau "Truk"
    private int durasi;     // Durasi parkir dalam jam

    // Tarif per jam untuk setiap jenis kendaraan
    private static final int TARIF_MOTOR = 2000;
    private static final int TARIF_MOBIL = 5000;
    private static final int TARIF_TRUK  = 10000;

    // Batas durasi untuk mendapatkan diskon
    private static final int BATAS_DISKON = 5;
    private static final double PERSEN_DISKON = 0.10;

    // Constructor menerima jenis kendaraan
    public Kendaraan(String jenis) {
        this.jenis = jenis;
        this.durasi = 0;
    }


    public double hitungBiaya(int durasiJam) {
        this.durasi = durasiJam;
        return kalkulasiBiaya();
    }

    public double hitungBiaya(int jamMasuk, int jamKeluar) {
        this.durasi = jamKeluar - jamMasuk;
        if (this.durasi <= 0) {
            System.out.println("[PERINGATAN] Jam keluar harus lebih besar dari jam masuk. Durasi diset ke 1 jam.");
            this.durasi = 1;
        }
        return kalkulasiBiaya();
    }

    private double kalkulasiBiaya() {
        int tarifPerJam = getTarifPerJam();
        double totalBiaya = (double) tarifPerJam * durasi;

        // Terapkan diskon jika durasi parkir melebihi batas
        if (durasi > BATAS_DISKON) {
            totalBiaya = totalBiaya * (1 - PERSEN_DISKON);
        }
        return totalBiaya;
    }

    /**
     * Menentukan tarif per jam berdasarkan jenis kendaraan.
     */
    private int getTarifPerJam() {
        switch (jenis.toLowerCase()) {
            case "motor": return TARIF_MOTOR;
            case "mobil": return TARIF_MOBIL;
            case "truk":  return TARIF_TRUK;
            default:
                System.out.println("[PERINGATAN] Jenis kendaraan tidak dikenal. Menggunakan tarif motor.");
                return TARIF_MOTOR;
        }
    }

    /**
     * Menampilkan ringkasan parkir: jenis, durasi, dan total biaya.
     */
    public void tampilkanRingkasan(double totalBiaya) {
        System.out.println("\n---- PARKING SUMMARY ----");
        System.out.printf("Vehicle Type  : %s%n", jenis);
        System.out.printf("Parking Time  : %d hour(s)%s%n", durasi, durasi > BATAS_DISKON ? " (Diskon 10% applied)" : "");
        System.out.printf("Total Fee     : Rp%.1f%n", totalBiaya);
    }

    public String getJenis() { return jenis; }
    public int getDurasi() { return durasi; }
}
