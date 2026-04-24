package jawaban3;

import java.util.Random;

public class LotreBoard {
    private static final int BARIS = 4;
    private static final int KOLOM = 5;
    private static final int JUMLAH_BOM = 2;

    char[][] board;
    boolean[][] revealed;
    int[][] data;

    private boolean bomDitemukan;
    private int kotakAmanTerbuka;

    // Constructor: inisialisasi papan dan generate bom acak
    public LotreBoard() {
        board    = new char[BARIS][KOLOM];
        revealed = new boolean[BARIS][KOLOM];
        data     = new int[BARIS][KOLOM];
        bomDitemukan = false;
        kotakAmanTerbuka = 0;
        generateBoard();
    }


    public void generateBoard() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                data[i][j] = 0;
                board[i][j] = '*';
                revealed[i][j] = false;
            }
        }

        Random random = new Random();
        int bomDitempatkan = 0;
        while (bomDitempatkan < JUMLAH_BOM) {
            int r = random.nextInt(BARIS);
            int c = random.nextInt(KOLOM);
            // Pastikan posisi belum ada bom
            if (data[r][c] != 1) {
                data[r][c] = 1;
                bomDitempatkan++;
            }
        }
    }


    public void displayBoard() {
        System.out.println();
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }


    public boolean guess(int row, int col) {
        // Validasi batas papan
        if (row < 0 || row >= BARIS || col < 0 || col >= KOLOM) {
            System.out.println("[ERROR] Posisi di luar papan! Baris 0-3, Kolom 0-4.");
            return true; // Tidak ada efek, lanjut bermain
        }

        // Cek apakah kotak sudah dibuka sebelumnya
        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        // Tandai kotak sebagai sudah dibuka
        revealed[row][col] = true;

        if (data[row][col] == 1) {
            // Kena bom!
            board[row][col] = 'X';
            bomDitemukan = true;

            bukaSisaKotak();
            System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
            return false;
        } else {
            // Kotak aman
            board[row][col] = 'O';
            kotakAmanTerbuka++;
            System.out.println("Kotak Aman");
            return true;
        }
    }


    private void bukaSisaKotak() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                if (!revealed[i][j]) {
                    if (data[i][j] == 0) board[i][j] = 'O';
                    // Bom yang tidak disentuh tetap '*'
                }
            }
        }
    }

    public boolean isGameOver() {
        int totalKotakAman = (BARIS * KOLOM) - JUMLAH_BOM; // = 18
        return bomDitemukan || (kotakAmanTerbuka >= totalKotakAman);
    }

    public boolean isBomDitemukan() { return bomDitemukan; }
}
