package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalKendaraan = 0;
        double totalBiayaSeluruh = 0;

        System.out.println("======== Welcome to ParkingChan ========");

        boolean lanjut = true;
        while (lanjut) {

            String jenis = "";
            while (true) {
                System.out.print("\nEnter vehicle type (Motor/Mobil/Truk) : ");
                jenis = scanner.nextLine().trim();
                if (jenis.equalsIgnoreCase("motor") ||
                    jenis.equalsIgnoreCase("mobil") ||
                    jenis.equalsIgnoreCase("truk")) {
                    break;
                }
                System.out.println("[ERROR] Jenis kendaraan tidak valid. Pilih Motor, Mobil, atau Truk.");
            }

            Kendaraan kendaraan = new Kendaraan(jenis);
            double biaya = 0;

            // ---- Pilih cara input durasi ----
            String caraInput = "";
            while (true) {
                System.out.print("Enter Duration (Manual/Time): ");
                caraInput = scanner.nextLine().trim();
                if (caraInput.equalsIgnoreCase("manual") ||
                    caraInput.equalsIgnoreCase("time")) {
                    break;
                }
                System.out.println("[ERROR] Pilih 'Manual' atau 'Time'.");
            }

            if (caraInput.equalsIgnoreCase("manual")) {
                // Overload 1: Input langsung jumlah jam
                int durasiJam = 0;
                while (true) {
                    System.out.print("Enter Duration (in hour): ");
                    try {
                        durasiJam = Integer.parseInt(scanner.nextLine().trim());
                        if (durasiJam <= 0) {
                            System.out.println("[ERROR] Durasi harus lebih dari 0.");
                            continue;
                        }
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Masukkan angka yang valid.");
                    }
                }
                biaya = kendaraan.hitungBiaya(durasiJam);

            } else {
                // Overload 2: Input jam masuk dan jam keluar
                int jamMasuk = 0, jamKeluar = 0;
                while (true) {
                    try {
                        System.out.print("Enter entry time  : ");
                        jamMasuk = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Enter exit time   : ");
                        jamKeluar = Integer.parseInt(scanner.nextLine().trim());
                        if (jamKeluar <= jamMasuk) {
                            System.out.println("[ERROR] Jam keluar harus lebih besar dari jam masuk.");
                            continue;
                        }
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Masukkan angka yang valid.");
                    }
                }
                biaya = kendaraan.hitungBiaya(jamMasuk, jamKeluar);
            }

            // Tampilkan ringkasan parkir kendaraan ini
            kendaraan.tampilkanRingkasan(biaya);

            // Akumulasi total
            totalKendaraan++;
            totalBiayaSeluruh += biaya;

            // Tanya apakah ingin menambah kendaraan lagi
            System.out.print("\nAdd another vehicle? (y/n): ");
            String jawaban = scanner.nextLine().trim();
            if (!jawaban.equalsIgnoreCase("y")) {
                lanjut = false;
            }
        }

        // Tampilkan ringkasan akhir setelah semua kendaraan diproses
        System.out.println("\n======== FINAL REPORT ========");
        System.out.printf("Total Vehicle Final       : %d%n", totalKendaraan);
        System.out.printf("Total Parking Fees Final  : %.1f%n", totalBiayaSeluruh);
        System.out.println("Thank You.....");

        scanner.close();
    }
}
