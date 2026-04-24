package jawaban1;

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Perusahaan perusahaan = new Perusahaan("PT. IKLC Nusantara");

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("  SISTEM MANAJEMEN DATA KARYAWAN");
        System.out.println("  PT. IKLC Nusantara");
        System.out.println("=========================================");

        boolean jalan = true;
        while (jalan) {
            tampilkanMenu();
            System.out.print("Masukkan pilihan: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1": tambahKaryawan(); break;
                case "2": hapusKaryawan(); break;
                case "3": ubahPosisi(); break;
                case "4": ubahGaji(); break;
                case "5": perusahaan.tampilkanSemuaKaryawan(); break;
                case "6": cariKaryawan(); break;
                case "7": filterPosisi(); break;
                case "8": perusahaan.laporanTotalGaji(); break;
                case "9":
                    System.out.println("Terima kasih. Program selesai.");
                    jalan = false;
                    break;
                default:
                    System.out.println("[ERROR] Pilihan tidak valid. Coba lagi.");
            }
        }
        scanner.close();
    }

    // Menampilkan menu utama
    static void tampilkanMenu() {
        System.out.println("\n--- MENU UTAMA ---");
        System.out.println("1. Tambah Karyawan");
        System.out.println("2. Hapus Karyawan");
        System.out.println("3. Ubah Posisi Karyawan");
        System.out.println("4. Ubah Gaji Karyawan");
        System.out.println("5. Tampilkan Semua Karyawan");
        System.out.println("6. Cari Karyawan by ID");
        System.out.println("7. Filter Berdasarkan Posisi");
        System.out.println("8. Laporan Total Gaji");
        System.out.println("9. Keluar");
    }

    // Input data karyawan baru
    static void tambahKaryawan() {
        System.out.println("\n-- Tambah Karyawan Baru --");
        System.out.print("Masukkan ID     : ");
        String id = scanner.nextLine().trim();
        System.out.print("Masukkan Nama   : ");
        String nama = scanner.nextLine().trim();
        System.out.print("Masukkan Posisi : ");
        String posisi = scanner.nextLine().trim();
        System.out.print("Masukkan Divisi : ");
        String divisi = scanner.nextLine().trim();

        double gaji = 0;
        while (true) {
            System.out.print("Masukkan Gaji   : ");
            try {
                gaji = Double.parseDouble(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input gaji tidak valid. Masukkan angka.");
            }
        }

        System.out.print("Tanggal Bergabung (cth: 2024-01-15): ");
        String tanggal = scanner.nextLine().trim();

        // Buat objek karyawan dan tambahkan ke perusahaan
        Karyawan karyawan = new Karyawan(id, nama, posisi, gaji, divisi, tanggal);
        perusahaan.tambahKaryawan(karyawan);
    }

    // Hapus karyawan berdasarkan ID
    static void hapusKaryawan() {
        System.out.println("\n-- Hapus Karyawan --");
        System.out.print("Masukkan ID karyawan yang akan dihapus: ");
        String id = scanner.nextLine().trim();
        perusahaan.hapusKaryawan(id);
    }

    // Ubah posisi karyawan
    static void ubahPosisi() {
        System.out.println("\n-- Ubah Posisi Karyawan --");
        System.out.print("Masukkan ID karyawan: ");
        String id = scanner.nextLine().trim();
        System.out.print("Masukkan posisi baru: ");
        String posisiBaru = scanner.nextLine().trim();
        perusahaan.ubahPosisi(id, posisiBaru);
    }

    // Ubah gaji karyawan
    static void ubahGaji() {
        System.out.println("\n-- Ubah Gaji Karyawan --");
        System.out.print("Masukkan ID karyawan: ");
        String id = scanner.nextLine().trim();
        double gajiBaru = 0;
        while (true) {
            System.out.print("Masukkan gaji baru: ");
            try {
                gajiBaru = Double.parseDouble(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input tidak valid. Masukkan angka.");
            }
        }
        perusahaan.ubahGaji(id, gajiBaru);
    }

    // Cari karyawan berdasarkan ID
    static void cariKaryawan() {
        System.out.println("\n-- Cari Karyawan --");
        System.out.print("Masukkan ID karyawan: ");
        String id = scanner.nextLine().trim();
        Karyawan hasil = perusahaan.cariKaryawanById(id);
        if (hasil != null) {
            System.out.println("Ditemukan: " + hasil);
        } else {
            System.out.println("[INFO] Karyawan dengan ID '" + id + "' tidak ditemukan.");
        }
    }

    // Filter karyawan berdasarkan posisi
    static void filterPosisi() {
        System.out.println("\n-- Filter Berdasarkan Posisi --");
        System.out.print("Masukkan posisi yang dicari: ");
        String posisi = scanner.nextLine().trim();
        perusahaan.filterBerdasarkanPosisi(posisi);
    }
}
