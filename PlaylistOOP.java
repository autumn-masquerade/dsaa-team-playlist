/*
 * Group 7
 * Karel Ivan Sukan - 2602197103
 * Daffa Maulana Razaky - 2902858143
 * Kefriyan Deyana - 2902870602
 * Rizky Ardiansyah - 2902847751
 */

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
        System.out.println("Durasi: " + durasi);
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

/** Class Playlist menyimpan kumpulan objek Lagu di dalam array berkapasitas tetap. */
class Playlist {
    private Lagu[] daftarLagu;
    private int jumlahLagu;

    public Playlist(int kapasitas) {
        this.daftarLagu = new Lagu[kapasitas];
        this.jumlahLagu = 0;
    }

    /** Menambahkan lagu ke slot kosong berikutnya di array, atau mengembalikan false kalau array sudah penuh. */
    public boolean tambah(Lagu lagu) {
        if (jumlahLagu >= daftarLagu.length) {
            return false;
        }
        daftarLagu[jumlahLagu] = lagu;
        jumlahLagu++;
        return true;
    }

    /** Mengambil lagu pada index tertentu (null kalau index tidak valid). */
    public Lagu getLagu(int index) {
        if (index < 0 || index >= jumlahLagu) {
            return null;
        }
        return daftarLagu[index];
    }

    public int getJumlahLagu() {
        return jumlahLagu;
    }

    public int getKapasitas() {
        return daftarLagu.length;
    }

    /** Mengubah menit dan detik (contoh 4:48) menjadi menit desimal (4.8) agar bisa disimpan dan dihitung rata-ratanya. */
    public static double keMenit(int menit, int detik) {
        return menit + detik / 60.0;
    }

    /** Mengubah menit desimal kembali menjadi teks m:ss untuk ditampilkan. */
    public static String formatDurasi(double durasiMenit) {
        int totalDetik = (int) Math.round(durasiMenit * 60);
        return String.format("%d:%02d", totalDetik / 60, totalDetik % 60);
    }
}

/** Class User adalah parent class abstract untuk Admin dan Member yang mewajibkan setiap child punya tampilkanAkses() sendiri. */
abstract class User {
    private String nama;
    private String peran;

    public User(String nama, String peran) {
        this.nama = nama;
        this.peran = peran;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getPeran() {
        return peran;
    }

    public void setPeran(String peran) {
        this.peran = peran;
    }

    /** Menampilkan seluruh lagu di playlist dengan loop array, dan diwariskan ke Admin maupun Member. */
    public void lihatDaftarLagu(Playlist playlist) {
        System.out.println("=== Daftar Lagu (" + playlist.getJumlahLagu() + " lagu) ===");
        if (playlist.getJumlahLagu() == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }
        for (int i = 0; i < playlist.getJumlahLagu(); i++) {
            Lagu lagu = playlist.getLagu(i);
            System.out.println((i + 1) + ". " + lagu.getJudul() + " - " + lagu.getArtis()
                    + " (" + Playlist.formatDurasi(lagu.getDurasi()) + ")");
        }
    }

    /** Method abstract yang isinya ditentukan oleh masing-masing child class (polymorphism). */
    public abstract void tampilkanAkses();
}

/** Class Admin adalah child dari User yang punya hak khusus menambahkan lagu ke playlist. */
class Admin extends User {

    public Admin(String nama) {
        super(nama, "Admin");
    }

    /** Membuat objek Lagu baru dan memasukkannya ke array playlist setelah judul, artis, dan durasi divalidasi. */
    public void tambahLagu(Playlist playlist, String judul, String artis, double durasi) {
        if (judul == null || judul.trim().isEmpty() || artis == null || artis.trim().isEmpty()) {
            System.out.println("Gagal: judul dan artis tidak boleh kosong.");
            return;
        }
        if (durasi <= 0) {
            System.out.println("Gagal: durasi harus lebih dari 0.");
            return;
        }
        Lagu laguBaru = new Lagu(judul, artis, durasi);
        if (playlist.tambah(laguBaru)) {
            System.out.println("[" + getNama() + "] Lagu \"" + judul + "\" berhasil ditambahkan.");
        } else {
            System.out.println("Gagal: playlist penuh (kapasitas " + playlist.getKapasitas() + ").");
        }
    }

    /** Override tampilkanAkses() untuk menampilkan hak akses Admin. */
    @Override
    public void tampilkanAkses() {
        System.out.println(getNama() + " (" + getPeran() + ") -> bisa MENAMBAHKAN lagu dan MELIHAT daftar lagu.");
    }
}

/** Class Member adalah child dari User yang bisa melihat, mencari, dan menghitung rata-rata durasi lagu. */
class Member extends User {

    public Member(String nama) {
        super(nama, "Member");
    }

    /** Mencari lagu berdasarkan judul dengan linear search dan mengembalikan null kalau tidak ditemukan. */
    public Lagu cariLagu(Playlist playlist, String judul) {
        for (int i = 0; i < playlist.getJumlahLagu(); i++) {
            Lagu lagu = playlist.getLagu(i);
            if (lagu.getJudul().equalsIgnoreCase(judul.trim())) {
                return lagu;
            }
        }
        return null;
    }

    /** Mencari lagu berdasarkan judul lalu menampilkan judul, artis, dan durasinya. */
    public void lihatDetailLagu(Playlist playlist, String judul) {
        System.out.println("Mencari \"" + judul + "\"...");
        Lagu hasil = cariLagu(playlist, judul);
        if (hasil != null) {
            System.out.println("Judul: " + hasil.getJudul());
            System.out.println("Artis: " + hasil.getArtis());
            System.out.println("Durasi: " + Playlist.formatDurasi(hasil.getDurasi()));
        } else {
            System.out.println("Lagu dengan judul \"" + judul + "\" tidak ditemukan.");
        }
    }

    /** Menghitung rata-rata durasi dengan menjumlahkan semua durasi lalu membaginya dengan jumlah lagu. */
    public double hitungRataRataDurasi(Playlist playlist) {
        int n = playlist.getJumlahLagu();
        if (n == 0) {
            return 0;
        }
        double total = 0;
        for (int i = 0; i < n; i++) {
            total += playlist.getLagu(i).getDurasi();
        }
        return total / n;
    }

    /** Override tampilkanAkses() untuk menampilkan hak akses Member. */
    @Override
    public void tampilkanAkses() {
        System.out.println(getNama() + " (" + getPeran() + ") -> bisa MELIHAT daftar, MENCARI lagu, dan menghitung RATA-RATA durasi.");
    }
}

/** Class utama yang menjalankan menu interaktif sistem playlist. */
public class PlaylistOOP {

    private static java.util.Scanner sc = new java.util.Scanner(System.in);

    /** Membaca angka pilihan menu dan meminta ulang kalau input bukan angka. */
    private static int bacaPilihan(String pesan) {
        while (true) {
            System.out.print(pesan);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka menu, coba lagi.");
            }
        }
    }

    /** Membaca input teks dan meminta ulang kalau inputnya kosong. */
    private static String bacaTeks(String pesan) {
        while (true) {
            System.out.print(pesan);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input tidak boleh kosong, coba lagi.");
        }
    }

    /** Membaca durasi dalam format m:ss atau desimal dan meminta ulang kalau formatnya salah. */
    private static double bacaDurasi(String pesan) {
        while (true) {
            System.out.print(pesan);
            String input = sc.nextLine().trim().replace(',', '.');
            try {
                double durasi;
                if (input.contains(":")) {
                    String[] bagian = input.split(":");
                    int menit = Integer.parseInt(bagian[0].trim());
                    int detik = Integer.parseInt(bagian[1].trim());
                    if (bagian.length != 2 || menit < 0 || detik < 0 || detik > 59) {
                        throw new NumberFormatException();
                    }
                    durasi = Playlist.keMenit(menit, detik);
                } else {
                    durasi = Double.parseDouble(input);
                }
                if (durasi <= 0) {
                    System.out.println("Durasi harus lebih dari 0, coba lagi.");
                    continue;
                }
                return durasi;
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Format durasi salah. Contoh: 4:48 atau 4.8");
            }
        }
    }

    /** Menampilkan menu Admin untuk menambah dan melihat lagu sampai Admin memilih kembali. */
    private static void menuAdmin(Admin admin, Playlist playlist) {
        while (true) {
            System.out.println();
            System.out.println("=== MENU ADMIN (" + admin.getNama() + ") ===");
            System.out.println("1. Tambah lagu");
            System.out.println("2. Lihat daftar lagu");
            System.out.println("0. Kembali ke menu utama");
            int pilih = bacaPilihan("Pilih menu: ");
            System.out.println();

            switch (pilih) {
                case 1:
                    String judul = bacaTeks("Masukkan judul lagu  : ");
                    String artis = bacaTeks("Masukkan nama artis  : ");
                    double durasi = bacaDurasi("Masukkan durasi (m:ss): ");
                    admin.tambahLagu(playlist, judul, artis, durasi);
                    break;
                case 2:
                    admin.lihatDaftarLagu(playlist);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Menu tidak tersedia, pilih 0-2.");
            }
        }
    }

    /** Menampilkan menu Member untuk melihat, mencari, dan menghitung rata-rata lagu sampai Member memilih kembali. */
    private static void menuMember(Member member, Playlist playlist) {
        while (true) {
            System.out.println();
            System.out.println("=== MENU MEMBER (" + member.getNama() + ") ===");
            System.out.println("1. Lihat daftar lagu");
            System.out.println("2. Cari & lihat detail lagu (berdasarkan judul)");
            System.out.println("3. Hitung rata-rata durasi lagu");
            System.out.println("0. Kembali ke menu utama");
            int pilih = bacaPilihan("Pilih menu: ");
            System.out.println();

            switch (pilih) {
                case 1:
                    member.lihatDaftarLagu(playlist);
                    break;
                case 2:
                    String judul = bacaTeks("Masukkan judul lagu yang dicari: ");
                    member.lihatDetailLagu(playlist, judul);
                    break;
                case 3:
                    if (playlist.getJumlahLagu() == 0) {
                        System.out.println("Playlist masih kosong, belum bisa menghitung rata-rata.");
                    } else {
                        double rata = member.hitungRataRataDurasi(playlist);
                        System.out.println("Jumlah lagu        : " + playlist.getJumlahLagu());
                        System.out.println("Rata-rata durasi   : "
                                + String.format(java.util.Locale.US, "%.2f", rata) + " menit ("
                                + Playlist.formatDurasi(rata) + ")");
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Menu tidak tersedia, pilih 0-3.");
            }
        }
    }

    /** Menyiapkan data awal lalu menjalankan menu utama sampai user memilih keluar. */
    public static void main(String[] args) {
        // Kapasitas array 10 slot
        Playlist playlist = new Playlist(10);

        Admin admin = new Admin("Group 7");
        Member member = new Member("Guest"); // nama asli diisi user saat login

        // Data awal: 5 lagu langsung dimasukkan ke array playlist
        playlist.tambah(new Lagu("MERAK", "Bin Idris", Playlist.keMenit(4, 48)));
        playlist.tambah(new Lagu("Malaikat", "Themilo", Playlist.keMenit(5, 28)));
        playlist.tambah(new Lagu("One Only", "Pamungkas", Playlist.keMenit(4, 15)));
        playlist.tambah(new Lagu("A Sorrowful Reunion", "Reality Club", Playlist.keMenit(4, 20)));
        playlist.tambah(new Lagu("Watermelon Ham", "Elephant Kind", Playlist.keMenit(4, 19)));

        // Polymorphism: array bertipe User berisi objek Admin dan Member.
        User[] daftarUser = { admin, member };

        System.out.println();
        System.out.println("==========================================");
        System.out.println("   SISTEM MANAJEMEN PLAYLIST MUSIK - G7   ");
        System.out.println("==========================================");

        while (true) {
            System.out.println();
            System.out.println("=== MENU UTAMA ===");
            System.out.println("Masuk sebagai:");
            System.out.println("1. Admin  (" + admin.getNama() + ")");
            System.out.println("2. Member");
            System.out.println("0. Keluar");
            int pilih = bacaPilihan("Pilih peran: ");

            if (pilih == 0) {
                System.out.println("Terima kasih sudah memakai sistem playlist. Sampai jumpa!");
                break;
            }
            if (pilih < 1 || pilih > daftarUser.length) {
                System.out.println("Pilihan tidak tersedia, pilih 0-2.");
                continue;
            }

            // Variabel bertipe User yang tampilkanAkses()-nya mengikuti objek aslinya (polymorphism).
            User userAktif = daftarUser[pilih - 1];

            // Kalau masuk sebagai Member, nama diisi sendiri oleh user lewat setter.
            if (userAktif instanceof Member) {
                String namaMember = bacaTeks("Masukkan nama Anda: ");
                userAktif.setNama(namaMember);
            }

            System.out.println();
            System.out.println("Login berhasil.");
            userAktif.tampilkanAkses();

            // Arahkan ke menu yang sesuai dengan jenis user
            if (userAktif instanceof Admin) {
                menuAdmin((Admin) userAktif, playlist);
            } else if (userAktif instanceof Member) {
                menuMember((Member) userAktif, playlist);
            }
        }

        sc.close();
    }
}
