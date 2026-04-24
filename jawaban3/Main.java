package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to E-Lottery Gosok");
        System.out.println("(Papan 4 baris x 5 kolom | 2 bom tersembunyi)");
        System.out.println("Tebak kotak dengan aman dan hindari bom!\n");

        // Inisialisasi papan permainan
        LotreBoard board = new LotreBoard();
        board.displayBoard();

        // Loop utama permainan
        while (!board.isGameOver()) {
            System.out.print("Masukkan tebakan anda (baris dan kolom) : ");
            String inputLine = scanner.nextLine().trim();

            // Parsing input "baris kolom" (dipisah spasi)
            String[] parts = inputLine.split("\\s+");
            if (parts.length != 2) {
                System.out.println("[ERROR] Format salah. Contoh: 0 3");
                continue;
            }

            int row, col;
            try {
                row = Integer.parseInt(parts[0]);
                col = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Masukkan angka yang valid.");
                continue;
            }

            // Proses tebakan
            board.guess(row, col);

            // Tampilkan papan setelah setiap tebakan
            board.displayBoard();
        }

        // Pesan akhir permainan
        if (!board.isBomDitemukan()) {
            System.out.println("Selamat anda menang");
        }

        scanner.close();
    }
}
