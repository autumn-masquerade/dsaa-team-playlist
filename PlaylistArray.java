/**
 * Group 7
 * Karel Ivan Sukan - 2602197103
 * Daffa Maulana Razaky - 2902858143
 * Kefriyan Deyana - 2902870602
 * Rizky Ardiansyah - 2902847751
 */

import java.util.Scanner;

class Lagu {
    private String judul;
    private String artis;
    private double durasi;

    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    /** Menampilkan detail informasi lagu
     * @return
     */
    public void tampilkanInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Artis: " + artis);

        int totalDetik = (int) Math.round(durasi * 60);
        int menit = totalDetik / 60;
        int detik = totalDetik % 60;
        String outDurasi = String.format("%d:%02d", menit, detik);
        System.out.println("Durasi: " + outDurasi);
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getArtis() {
        return artis;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public double getDurasi() {
        return durasi;
    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }
}

class PlaylistArray {
    private Lagu[] playlist;
    private int jumlahLagu;
    private static final int MAKSIMUM_LAGU = 10;
    private Scanner sc;

    public PlaylistArray(Scanner sc) {
        this.playlist = new Lagu[MAKSIMUM_LAGU];
        this.jumlahLagu = 0;
        this.sc = sc;
    }

    /** Menampilkan semua lagu yang ada di playlist
     * @return
     */
    public void tampilkanSemuaLagu() {
        // Memberitahu bahwa playlist kosong dan memberhentikan proses
        if (jumlahLagu < 1) {
            System.out.println("Tidak ada lagu untuk ditampilkan! Tambahkan lagu terlebih dahulu.");
            return;
        }

        for (int i = 0; i < jumlahLagu; i++) {
            System.out.println(i + 1 + ". " + playlist[i].getArtis() + " - " + playlist[i].getJudul());
        }
    }

    /** Menambahkan lagu ke playlist menggunakan input
     * @return
     */
    public void tambahLagu() {
        // Menampilkan informasi playlist sudah mencapai batas maksimum dan memberhentikan proses
        if (jumlahLagu >= MAKSIMUM_LAGU) {
            System.out.println("Maksimum lagu yang dapat ditambahkan adalah " + MAKSIMUM_LAGU + " lagu!");
            return;
        }

        System.out.print("Masukkan Judul: ");
        String judul = sc.nextLine().trim();

        System.out.print("Masukkan Nama Artis: ");
        String artis = sc.nextLine().trim();

        System.out.print("Masukkan Durasi (menit:detik): ");

        // Memisahkan menit dan detik kemudian mengubah dan menggabungkannya menjadi format double
        String[] bagian = sc.nextLine().trim().split(":");
        int menit = Integer.parseInt(bagian[0].trim());
        int detik = Integer.parseInt(bagian[1].trim());
        double durasi = menit + (detik / 60.0);

        // Validasi input
        if (judul.isEmpty() || artis.isEmpty() || durasi <= 0) {
            System.out.println("Error: Data yang dimasukkan tidak sesuai!");
            return;
        }

        playlist[jumlahLagu] = new Lagu(judul, artis, durasi);
        jumlahLagu++;
        System.out.println("[Ditambahkan] " + artis + " - " + judul);
    }

    /** Menghapus lagu dari playlist berdasarkan judul
     * @return
     */
    public void hapusLagu() {
        tampilkanSemuaLagu();
        if (jumlahLagu <= 0) return;

        System.out.print("Masukkan judul yang akan dihapus: ");
        String targetJudul = sc.nextLine().trim();

        // Mencari indeks berdasarkan judul
        int indeksDitemukan = -1;
        for (int i = 0; i < jumlahLagu; i++) {
            if (playlist[i].getJudul().equalsIgnoreCase(targetJudul)) {
                indeksDitemukan = i;
                break;
            }
        }

        // Memberikan informasi bahwa judul tidak ditemukan
        if (indeksDitemukan == -1) {
            System.out.println("Judul \"" + targetJudul + "\" tidak ditemukan.");
            return;
        }

        String laguTerhapus = playlist[indeksDitemukan].getArtis() + " - " + playlist[indeksDitemukan].getJudul();

        // Menggeser elemen setelah indeks yang ditemukan agar tetap rapat
        for (int i = indeksDitemukan; i < jumlahLagu - 1; i++) {
            playlist[i] = playlist[i + 1];
        }

        // Mengosongkan elemen terakhir
        playlist[jumlahLagu - 1] = null;
        jumlahLagu--;

        System.out.println("[Terhapus] " + laguTerhapus);
    }

    /** Mencari lagu berdasarkan judul dan menampikan informasi lengkap lagu
     * @return
     */
    public void cariLagu() {
        tampilkanSemuaLagu();
        if (jumlahLagu <= 0) return;

        System.out.print("Masukkan judul: ");
        String targetJudul = sc.nextLine().trim();

        // Mencari data lagu berdasarkan judul
        boolean ditemukan = false;
        for (int i = 0; i < jumlahLagu; i++) {
            // Menampilkan semua lagu dengan judul yang sama
            if (playlist[i].getJudul().equalsIgnoreCase(targetJudul)) {
                playlist[i].tampilkanInfo();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Judul \"" + targetJudul + "\" tidak ditemukan.");
        }
    }

    public void urutkanLaguBerdasarkanDurasi() {}

    public Lagu[] getPlaylist() {
        return playlist;
    }

    public void setPlaylist(Lagu[] playlist) {
        this.playlist = playlist;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PlaylistArray playlistArray = new PlaylistArray(sc);

        int opsi = 0;
        while (opsi != 5) {
            System.out.println("=== Menu Playlist Musik ===");
            System.out.println("1. Tampilkan semua lagu");
            System.out.println("2. Tambah lagu baru");
            System.out.println("3. Hapus lagu berdasarkan judul");
            System.out.println("4. Cari lagu berdasarkan judul");
            System.out.println("5. Keluar");

            System.out.print("Masukkan opsi (1-5): ");
            opsi = Integer.parseInt(sc.nextLine().trim());

            switch (opsi) {
                case 1:
                    playlistArray.tampilkanSemuaLagu();
                    System.out.println();
                    break;
                case 2:
                    playlistArray.tambahLagu();
                    System.out.println();
                    break;
                case 3:
                    playlistArray.hapusLagu();
                    System.out.println();
                    break;
                case 4:
                    playlistArray.cariLagu();
                    System.out.println();
                    break;
                case 5:
                    opsi = 5;
                    break;
                default:
                    System.out.println("Mohon pilih opsi antara 1-5!");
            }
        }

        sc.close();
    }
}
