package jawaban1;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Perusahaan {
    private String namaPerusahaan;
    private List<Karyawan> daftarKaryawan;

    // Constructor
    public Perusahaan(String namaPerusahaan) {
        this.namaPerusahaan = namaPerusahaan;
        this.daftarKaryawan = new ArrayList<>();
    }

    /**
     * Menambahkan karyawan baru ke daftar.
     * Validasi: ID tidak boleh duplikat, gaji tidak boleh negatif.
     */
    public boolean tambahKaryawan(Karyawan karyawan) {
        // Cek duplikat ID
        if (cariKaryawanById(karyawan.getId()) != null) {
            System.out.println("[ERROR] ID '" + karyawan.getId() + "' sudah digunakan. Gunakan ID yang berbeda.");
            return false;
        }
        // Validasi gaji tidak negatif
        if (karyawan.getGaji() < 0) {
            System.out.println("[ERROR] Gaji tidak boleh negatif.");
            return false;
        }
        daftarKaryawan.add(karyawan);
        System.out.println("[SUKSES] Karyawan '" + karyawan.getNama() + "' berhasil ditambahkan.");
        return true;
    }

    public boolean hapusKaryawan(String id) {
        Karyawan target = cariKaryawanById(id);
        if (target == null) {
            System.out.println("[ERROR] Karyawan dengan ID '" + id + "' tidak ditemukan.");
            return false;
        }
        daftarKaryawan.remove(target);
        System.out.println("[SUKSES] Karyawan '" + target.getNama() + "' berhasil dihapus.");
        return true;
    }

    public boolean ubahPosisi(String id, String posisiBaru) {
        Karyawan target = cariKaryawanById(id);
        if (target == null) {
            System.out.println("[ERROR] Karyawan dengan ID '" + id + "' tidak ditemukan.");
            return false;
        }
        String posisiLama = target.getPosisi();
        target.setPosisi(posisiBaru);
        System.out.println("[SUKSES] Posisi '" + target.getNama() + "' diubah dari '" + posisiLama + "' menjadi '" + posisiBaru + "'.");
        return true;
    }

    public boolean ubahGaji(String id, double gajiBaru) {
        if (gajiBaru < 0) {
            System.out.println("[ERROR] Gaji tidak boleh negatif.");
            return false;
        }
        Karyawan target = cariKaryawanById(id);
        if (target == null) {
            System.out.println("[ERROR] Karyawan dengan ID '" + id + "' tidak ditemukan.");
            return false;
        }
        double gajiLama = target.getGaji();
        target.setGaji(gajiBaru);
        System.out.printf("[SUKSES] Gaji '%s' diubah dari Rp%,.0f menjadi Rp%,.0f.%n",
                target.getNama(), gajiLama, gajiBaru);
        return true;
    }

    public void tampilkanSemuaKaryawan() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("[INFO] Belum ada karyawan terdaftar.");
            return;
        }
        System.out.println("\n========== DAFTAR KARYAWAN " + namaPerusahaan.toUpperCase() + " ==========");
        for (int i = 0; i < daftarKaryawan.size(); i++) {
            System.out.printf("%2d. %s%n", i + 1, daftarKaryawan.get(i));
        }
        System.out.println("Total Karyawan: " + daftarKaryawan.size());
        System.out.println("=====================================================");
    }

    public Karyawan cariKaryawanById(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equalsIgnoreCase(id)) return k;
        }
        return null;
    }

    public void filterBerdasarkanPosisi(String posisi) {
        List<Karyawan> hasil = daftarKaryawan.stream()
                .filter(k -> k.getPosisi().equalsIgnoreCase(posisi))
                .collect(Collectors.toList());
        if (hasil.isEmpty()) {
            System.out.println("[INFO] Tidak ada karyawan dengan posisi '" + posisi + "'.");
            return;
        }
        System.out.println("\n--- Karyawan dengan Posisi: " + posisi + " ---");
        hasil.forEach(k -> System.out.println(k));
    }


    public void laporanTotalGaji() {
        double total = daftarKaryawan.stream().mapToDouble(Karyawan::getGaji).sum();
        System.out.printf("%n===== LAPORAN TOTAL GAJI =====%n");
        System.out.printf("Jumlah Karyawan : %d orang%n", daftarKaryawan.size());
        System.out.printf("Total Gaji      : Rp%,.0f%n", total);
        System.out.println("==============================");
    }
}
