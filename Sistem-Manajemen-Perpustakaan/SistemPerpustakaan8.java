import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

public class SistemPerpustakaan8 {

    // Scanner dibuat static agar bisa dipakai di semua method
    static Scanner scanner = new Scanner(System.in);
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // Struktur data menggunakan ArrayList untuk menyimpan data dalam bentuk array
    // Data Buku: [judul, kode, pengarang]
    static ArrayList<String[]> daftarBuku = new ArrayList<>();

    // Data Anggota: [id, nama]
    static ArrayList<String[]> daftarAnggota = new ArrayList<>();

    // Data Peminjaman: [idAnggota, kodeBuku, tanggalPinjam, lamaPinjam,
    // tanggalHarusKembali]
    static ArrayList<String[]> daftarPeminjaman = new ArrayList<>();

    // Data Pengembalian: [idAnggota, kodeBuku, tanggalKembali, denda]
    static ArrayList<String[]> daftarPengembalian = new ArrayList<>();

    // Konstanta
    static final int BATAS_HARI_PINJAM = 7;
    static final int BATAS_BUKU_PER_ANGGOTA = 3;

    public static void main(String[] args) {
        tambahDataDummy();

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n=== APLIKASI PERPUSTAKAAN ===");
            System.out.println("1. Menu Utama");
            System.out.println("2. Transaksi Peminjaman");
            System.out.println("3. Transaksi Pengembalian");
            System.out.println("4. Laporan");
            System.out.println("5. Edit Data");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    showMenuUtama();
                    break;
                case "2":
                    showTransaksiPeminjaman();
                    break;
                case "3":
                    showTransaksiPengembalian();
                    break;
                case "4":
                    showLaporan();
                    break;
                case "5":
                    showEditData();
                    break;
                case "0":
                    System.out.println("Terima kasih telah menggunakan aplikasi ini.");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
    }

    // Method untuk menambahkan data dummy
    static void tambahDataDummy() {
        // 20 Data Buku Dummy: [judul, kode, pengarang]
        daftarBuku.add(new String[] { "Laut Bercerita", "B001", "Leila S. Chudori" });
        daftarBuku.add(new String[] { "Pulang", "B002", "Leila S. Chudori" });
        daftarBuku.add(new String[] { "Bumi Manusia", "B003", "Pramoedya Ananta Toer" });
        daftarBuku.add(new String[] { "Anak Semua Bangsa", "B004", "Pramoedya Ananta Toer" });
        daftarBuku.add(new String[] { "Jejak Langkah", "B005", "Pramoedya Ananta Toer" });
        daftarBuku.add(new String[] { "Rindu", "B006", "Tere Liye" });
        daftarBuku.add(new String[] { "Bumi", "B007", "Tere Liye" });
        daftarBuku.add(new String[] { "Bulan", "B008", "Tere Liye" });
        daftarBuku.add(new String[] { "Matahari", "B009", "Tere Liye" });
        daftarBuku.add(new String[] { "Komet", "B010", "Tere Liye" });
        daftarBuku.add(new String[] { "Komet Minor", "B011", "Tere Liye" });
        daftarBuku.add(new String[] { "Hujan", "B012", "Tere Liye" });
        daftarBuku.add(new String[] { "Negeri 5 Menara", "B013", "Ahmad Fuadi" });
        daftarBuku.add(new String[] { "Ranah 3 Warna", "B014", "Ahmad Fuadi" });
        daftarBuku.add(new String[] { "Rantau 1 Muara", "B015", "Ahmad Fuadi" });
        daftarBuku.add(new String[] { "Laskar Pelangi", "B016", "Andrea Hirata" });
        daftarBuku.add(new String[] { "Sang Pemimpi", "B017", "Andrea Hirata" });
        daftarBuku.add(new String[] { "Edensor", "B018", "Andrea Hirata" });
        daftarBuku.add(new String[] { "Ayah", "B019", "Andrea Hirata" });
        daftarBuku.add(new String[] { "Orang-Orang Biasa", "B020", "Andrea Hirata" });

        // 10 Data Anggota Dummy: [id, nama]
        daftarAnggota.add(new String[] { "A001", "Andi Prasetyo" });
        daftarAnggota.add(new String[] { "A002", "Budi Santoso" });
        daftarAnggota.add(new String[] { "A003", "Citra Dewi" });
        daftarAnggota.add(new String[] { "A004", "Dian Kusuma" });
        daftarAnggota.add(new String[] { "A005", "Eko Nugroho" });
        daftarAnggota.add(new String[] { "A006", "Fajar Kurniawan" });
        daftarAnggota.add(new String[] { "A007", "Gita Lestari" });
        daftarAnggota.add(new String[] { "A008", "Hendra Saputra" });
        daftarAnggota.add(new String[] { "A009", "Indah Puspita" });
        daftarAnggota.add(new String[] { "A010", "Joko Widodo" });
    }

    // SUB-MENU UTAMA (DATA MASTER)
    static void showMenuUtama() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Tambah Data Buku");
            System.out.println("2. Tambah Data Anggota");
            System.out.println("0. Kembali ke Menu Awal");
            System.out.print("Pilih menu: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    tambahDataBuku();
                    break;
                case "2":
                    tambahDataAnggota();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // Method helper untuk mengecek apakah kode buku sudah ada
    static boolean isKodeBukuSudahAda(String kode) {
        for (String[] buku : daftarBuku) {
            if (buku[1].equals(kode)) {
                return true;
            }
        }
        return false;
    }

    // Method helper untuk mengecek apakah ID anggota sudah ada
    static boolean isIdAnggotaSudahAda(String id) {
        for (String[] anggota : daftarAnggota) {
            if (anggota[0].equals(id)) {
                return true;
            }
        }
        return false;
    }

    // Method untuk menambah data buku (dengan validasi unik kode)
    static void tambahDataBuku() {
        System.out.println("\n--- TAMBAH DATA BUKU ---");
        System.out.print("Masukkan Judul Buku: ");
        String judul = scanner.nextLine();

        // Validasi Kode Buku
        String kode;
        do {
            System.out.print("Masukkan Kode Buku: ");
            kode = scanner.nextLine();
            if (isKodeBukuSudahAda(kode)) {
                System.out.println(
                        "Kode buku '" + kode + "' sudah digunakan oleh buku lain. Silakan masukkan kode baru.");
            }
        } while (isKodeBukuSudahAda(kode));

        System.out.print("Masukkan Nama Pengarang: ");
        String pengarang = scanner.nextLine();

        daftarBuku.add(new String[] { judul, kode, pengarang });
        System.out.println("Buku berhasil ditambahkan!\n");
    }

    // Method untuk menambah data anggota (dengan validasi unik ID)
    static void tambahDataAnggota() {
        System.out.println("\n--- TAMBAH DATA ANGGOTA ---");

        // Validasi ID Anggota
        String id;
        do {
            System.out.print("Masukkan ID Peminjam: ");
            id = scanner.nextLine();
            if (isIdAnggotaSudahAda(id)) {
                System.out.println(
                        "ID anggota '" + id + "' sudah digunakan oleh anggota lain. Silakan masukkan ID baru.");
            }
        } while (isIdAnggotaSudahAda(id));

        System.out.print("Masukkan Nama Anggota: ");
        String nama = scanner.nextLine();

        daftarAnggota.add(new String[] { id, nama });
        System.out.println("Anggota berhasil ditambahkan!\n");
    }

    // SUB-MENU TRANSAKSI PEMINJAMAN
    static void showTransaksiPeminjaman() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- TRANSAKSI PEMINJAMAN ---");
            System.out.println("1. Input Peminjaman Baru");
            System.out.println("2. Cek Status Peminjaman");
            System.out.println("0. Kembali ke Menu Awal");
            System.out.print("Pilih menu: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    inputPeminjamanBaru();
                    break;
                case "2":
                    cekStatusPeminjaman();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // Method untuk input peminjaman baru dengan fitur multiple buku
    static void inputPeminjamanBaru() {
        System.out.print("Masukkan ID Anggota: ");
        String idAnggota = scanner.nextLine();
        String[] anggota = cariAnggota(idAnggota);
        if (anggota == null) {
            System.out.println("Anggota tidak ditemukan!");
            return;
        }

        // Cek jumlah buku yang sedang dipinjam oleh anggota ini
        int jumlahDipinjam = hitungBukuDipinjam(idAnggota);
        if (jumlahDipinjam >= BATAS_BUKU_PER_ANGGOTA) {
            System.out.println(
                    "Anggota " + anggota[1] + " sudah meminjam " + BATAS_BUKU_PER_ANGGOTA + " buku (maksimal).");
            System.out.println("Silakan kembalikan buku terlebih dahulu sebelum meminjam lagi.");
            return;
        }

        ArrayList<String> kodeBukuDipinjam = new ArrayList<>();
        boolean lanjutPinjam = true;

        while (lanjutPinjam && (jumlahDipinjam + kodeBukuDipinjam.size()) < BATAS_BUKU_PER_ANGGOTA) {
            tampilkanBukuTersedia();

            System.out.print("Masukkan Kode Buku: ");
            String kodeBuku = scanner.nextLine();
            String[] buku = cariBuku(kodeBuku);
            if (buku == null) {
                System.out.println("Buku tidak ditemukan!");
                continue;
            }

            // Cek apakah buku sudah dipilih dalam sesi ini
            if (kodeBukuDipinjam.contains(kodeBuku)) {
                System.out.println("Buku dengan kode " + kodeBuku + " sudah Anda pilih dalam sesi ini!");
                continue;
            }

            // Cek apakah buku sedang dipinjam
            if (isBukuSedangDipinjam(kodeBuku)) {
                System.out.println("Buku dengan kode " + kodeBuku + " sedang dipinjam!");
                continue;
            }

            kodeBukuDipinjam.add(kodeBuku);
            System.out.println("Buku '" + buku[0] + "' ditambahkan ke daftar peminjaman.");

            // Cek apakah sudah mencapai batas maksimal
            if (jumlahDipinjam + kodeBukuDipinjam.size() >= BATAS_BUKU_PER_ANGGOTA) {
                System.out.println(
                        "Anda telah mencapai batas maksimal peminjaman (" + BATAS_BUKU_PER_ANGGOTA + " buku).");
                break;
            }

            System.out.print("Apakah ada buku lain yang ingin dipinjam? (y/n): ");
            String jawaban = scanner.nextLine().trim().toLowerCase();
            if (!jawaban.equals("y")) {
                lanjutPinjam = false;
            }
        }

        if (kodeBukuDipinjam.isEmpty()) {
            System.out.println("Tidak ada buku yang dipinjam.");
            return;
        }

        // Input tanggal dan lama pinjam (maksimal 7 hari)
        System.out.print("Masukkan Tanggal Pinjam (YYYY-MM-DD): ");
        String tanggalPinjamStr = scanner.nextLine();
        LocalDate tanggalPinjam;
        try {
            tanggalPinjam = LocalDate.parse(tanggalPinjamStr, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Format tanggal salah. Gunakan YYYY-MM-DD.");
            return;
        }

        System.out.print("Lama peminjaman otomatis diatur ke " + BATAS_HARI_PINJAM + " hari.\n");
        int lamaPinjam = BATAS_HARI_PINJAM;

        LocalDate tanggalHarusKembali = tanggalPinjam.plusDays(lamaPinjam);

        // Simpan semua transaksi peminjaman
        System.out.println("\n--- RINGKASAN PEMINJAMAN ---");
        System.out.println("Anggota: " + anggota[1] + " (" + idAnggota + ")");
        System.out.println("Tanggal Pinjam: " + tanggalPinjamStr);
        System.out.println("Tanggal Harus Kembali: " + tanggalHarusKembali.format(formatter));
        System.out.println("Buku yang dipinjam:");

        for (String kodeBuku : kodeBukuDipinjam) {
            String[] buku = cariBuku(kodeBuku);
            daftarPeminjaman.add(new String[] {
                    idAnggota,
                    kodeBuku,
                    tanggalPinjamStr,
                    String.valueOf(lamaPinjam),
                    tanggalHarusKembali.format(formatter)
            });
            System.out.println("  - " + buku[0] + " (" + kodeBuku + ")");
        }
        System.out.println("Peminjaman berhasil dicatat!");
    }

    // Method untuk cek status peminjaman
    static void cekStatusPeminjaman() {
        System.out.print("Masukkan Kode Buku: ");
        String cekKode = scanner.nextLine();
        String[] bukuCek = cariBuku(cekKode);
        if (bukuCek == null) {
            System.out.println("Buku tidak ditemukan!");
            return;
        }

        boolean sedangDipinjamCek = false;
        for (String[] t : daftarPeminjaman) {
            if (t[1].equals(cekKode)) {
                if (!isBukuSudahDikembalikan(t[0], t[1], t[2])) {
                    sedangDipinjamCek = true;
                    String[] peminjam = cariAnggota(t[0]);
                    String namaPeminjam = (peminjam != null) ? peminjam[1] : "Tidak Ditemukan";
                    System.out.println("Buku sedang dipinjam oleh anggota ID: " + t[0] + " (" + namaPeminjam + ")");
                    System.out.println("Tanggal Harus Kembali: " + t[4]);
                    System.out.println("Batas peminjaman: " + BATAS_HARI_PINJAM
                            + " hari (akan kena denda jika lebih dari " + BATAS_HARI_PINJAM + " hari)");
                    break;
                }
            }
        }

        if (!sedangDipinjamCek) {
            System.out.println("Buku dengan kode " + cekKode + " tersedia untuk dipinjam.");
        }
    }

    // SUB-MENU TRANSAKSI PENGEMBALIAN
    static void showTransaksiPengembalian() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- TRANSAKSI PENGEMBALIAN ---");
            System.out.println("1. Input Pengembalian Buku");
            System.out.println("2. Hitung Denda");
            System.out.println("3. Cek Keterlambatan");
            System.out.println("0. Kembali ke Menu Awal");
            System.out.print("Pilih menu: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    inputPengembalianBuku();
                    break;
                case "2":
                    hitungDenda();
                    break;
                case "3":
                    cekKeterlambatan();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // Method untuk input pengembalian buku (input ID anggota saja, lalu pilih buku)
    static void inputPengembalianBuku() {
        System.out.println("\n--- INPUT PENGEMBALIAN BUKU ---");
        System.out.print("Masukkan ID Anggota: ");
        String idAnggota = scanner.nextLine();
        String[] anggota = cariAnggota(idAnggota);
        if (anggota == null) {
            System.out.println("Anggota tidak ditemukan!");
            return;
        }

        // Cari buku yang sedang dipinjam oleh anggota ini
        ArrayList<String[]> bukuDipinjam = cariBukuDipinjamAnggota(idAnggota);
        if (bukuDipinjam.isEmpty()) {
            System.out.println("Anggota dengan ID " + idAnggota + " tidak sedang meminjam buku apapun.");
            return;
        }

        System.out.println("Daftar buku yang sedang dipinjam oleh " + anggota[1] + ":");
        System.out.printf("%-5s %-20s %-30s %-15s%n", "No", "Kode Buku", "Judul Buku", "Tgl Harus Kembali");
        System.out.println("-------------------------------------------------------------------");
        int no = 1;
        for (String[] t : bukuDipinjam) {
            String[] buku = cariBuku(t[1]);
            String judulBuku = (buku != null) ? buku[0] : "Tidak Ditemukan";
            System.out.printf("%-5d %-20s %-30s %-15s%n", no, t[1], judulBuku, t[4]);
            no++;
        }

        System.out.print("Pilih nomor buku yang ingin dikembalikan: ");
        int pilihan;
        try {
            pilihan = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka.");
            return;
        }

        if (pilihan < 1 || pilihan > bukuDipinjam.size()) {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        String[] transaksiPinjam = bukuDipinjam.get(pilihan - 1);
        String[] buku = cariBuku(transaksiPinjam[1]);

        System.out.print("Masukkan Tanggal Kembali (YYYY-MM-DD): ");
        String tanggalKembaliStr = scanner.nextLine();
        LocalDate tanggalKembali;
        try {
            tanggalKembali = LocalDate.parse(tanggalKembaliStr, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Format tanggal salah. Gunakan YYYY-MM-DD.");
            return;
        }

        // Hitung keterlambatan dan denda menggunakan method non-void
        int denda = hitungDendaNonVoid(transaksiPinjam[4], tanggalKembaliStr);

        // Simpan transaksi pengembalian
        daftarPengembalian
                .add(new String[] { idAnggota, transaksiPinjam[1], tanggalKembaliStr, String.valueOf(denda) });

        System.out.println("Pengembalian berhasil dicatat!");
        System.out.println("Anggota: " + anggota[1]);
        System.out.println("Buku: " + buku[0]);
        System.out.println("Tanggal Harus Kembali: " + transaksiPinjam[4]);
        System.out.println("Tanggal Dikembalikan: " + tanggalKembaliStr);
        if (denda > 0) {
            LocalDate tglHarusKembali = LocalDate.parse(transaksiPinjam[4], formatter);
            long selisihHari = ChronoUnit.DAYS.between(tglHarusKembali, tanggalKembali);
            System.out.println("Terlambat: " + selisihHari + " hari");
            System.out.println("Denda keterlambatan: Rp " + denda);
        } else {
            System.out.println("Tidak ada denda (kembali tepat waktu atau lebih awal).");
        }
    }

    // Method non-void untuk menghitung denda
    static int hitungDendaNonVoid(String tanggalHarusKembali, String tanggalKembali) {
        LocalDate tglHarus = LocalDate.parse(tanggalHarusKembali, formatter);
        LocalDate tglKembali = LocalDate.parse(tanggalKembali, formatter);
        long selisihHari = ChronoUnit.DAYS.between(tglHarus, tglKembali);
        if (selisihHari > 0) {
            return (int) selisihHari * 10000;
        }
        return 0;
    }

    // Method untuk hitung denda
    static void hitungDenda() {
        System.out.println("\n--- HITUNG DENDA MANUAL ---");
        System.out.print("Masukkan ID Anggota: ");
        String idAnggota = scanner.nextLine();
        String[] anggota = cariAnggota(idAnggota);
        if (anggota == null) {
            System.out.println("Anggota tidak ditemukan!");
            return;
        }

        // Cari buku yang sedang dipinjam oleh anggota ini
        ArrayList<String[]> bukuDipinjam = cariBukuDipinjamAnggota(idAnggota);
        if (bukuDipinjam.isEmpty()) {
            System.out.println("Anggota dengan ID " + idAnggota + " tidak sedang meminjam buku apapun.");
            return;
        }

        System.out.println("Daftar buku yang sedang dipinjam oleh " + anggota[1] + ":");
        System.out.printf("%-5s %-20s %-30s %-15s%n", "No", "Kode Buku", "Judul Buku", "Tgl Harus Kembali");
        System.out.println("-------------------------------------------------------------------");
        int no = 1;
        for (String[] t : bukuDipinjam) {
            String[] buku = cariBuku(t[1]);
            String judulBuku = (buku != null) ? buku[0] : "Tidak Ditemukan";
            System.out.printf("%-5d %-20s %-30s %-15s%n", no, t[1], judulBuku, t[4]);
            no++;
        }

        System.out.print("Pilih nomor buku yang ingin dihitung dendanya: ");
        int pilihan;
        try {
            pilihan = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Input harus berupa angka.");
            return;
        }

        if (pilihan < 1 || pilihan > bukuDipinjam.size()) {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        String[] transaksiPinjam = bukuDipinjam.get(pilihan - 1);
        String[] buku = cariBuku(transaksiPinjam[1]);

        System.out.print("Masukkan Tanggal Kembali Simulasi (YYYY-MM-DD): ");
        String tanggalSimulasiStr = scanner.nextLine();
        LocalDate tanggalSimulasi;
        try {
            tanggalSimulasi = LocalDate.parse(tanggalSimulasiStr, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Format tanggal salah. Gunakan YYYY-MM-DD.");
            return;
        }

        int denda = hitungDendaNonVoid(transaksiPinjam[4], tanggalSimulasiStr);

        System.out.println("--- HASIL PERHITUNGAN DENDA ---");
        System.out.println("Anggota: " + anggota[1]);
        System.out.println("Buku: " + buku[0]);
        System.out.println("Tanggal Harus Kembali: " + transaksiPinjam[4]);
        System.out.println("Tanggal Simulasi Kembali: " + tanggalSimulasiStr);
        if (denda > 0) {
            LocalDate tglHarusKembali = LocalDate.parse(transaksiPinjam[4], formatter);
            long selisihHari = ChronoUnit.DAYS.between(tglHarusKembali, tanggalSimulasi);
            System.out.println("Keterlambatan: " + selisihHari + " hari");
            System.out.println("Denda yang dikenakan: Rp " + denda);
        } else if (ChronoUnit.DAYS.between(LocalDate.parse(transaksiPinjam[4], formatter), tanggalSimulasi) == 0) {
            System.out.println("Kembali tepat waktu. Denda: Rp 0");
        } else {
            System.out.println("Kembali lebih awal. Denda: Rp 0");
        }
    }

    // Method untuk cek keterlambatan
    static void cekKeterlambatan() {
        System.out.println("\n--- CEK KETERLAMBATAN PEMINJAMAN ---");
        System.out.print("Masukkan ID Anggota: ");
        String idAnggota = scanner.nextLine();
        String[] anggota = cariAnggota(idAnggota);
        if (anggota == null) {
            System.out.println("Anggota tidak ditemukan!");
            return;
        }

        ArrayList<String[]> bukuDipinjam = cariBukuDipinjamAnggota(idAnggota);
        if (bukuDipinjam.isEmpty()) {
            System.out.println("Anggota dengan ID " + idAnggota + " tidak sedang meminjam buku apapun.");
            return;
        }

        System.out.println("Status keterlambatan untuk " + anggota[1] + ":");
        System.out.printf("%-5s %-20s %-30s %-15s %-15s %-15s%n",
                "No", "Kode Buku", "Judul Buku", "Tgl Harus Kembali", "Tgl Hari Ini", "Status");
        System.out.println(
                "------------------------------------------------------------------------------------------------------------------");
        int no = 1;
        LocalDate hariIni = LocalDate.now();
        for (String[] t : bukuDipinjam) {
            String[] buku = cariBuku(t[1]);
            String judulBuku = (buku != null) ? buku[0] : "Tidak Ditemukan";
            LocalDate tanggalHarusKembali = LocalDate.parse(t[4], formatter);
            long selisihHari = ChronoUnit.DAYS.between(tanggalHarusKembali, hariIni);
            String status;
            if (selisihHari > 0) {
                status = "TERLAMBAT (" + selisihHari + " hari)";
            } else if (selisihHari == 0) {
                status = "HARI INI HARUS KEMBALI";
            } else {
                status = "BELUM JATUH TEMPO";
            }
            System.out.printf("%-5d %-20s %-30s %-15s %-15s %-15s%n",
                    no, t[1], judulBuku, t[4], hariIni.format(formatter), status);
            no++;
        }
    }

    // Method helper untuk mencari buku yang dipinjam oleh anggota
    static ArrayList<String[]> cariBukuDipinjamAnggota(String idAnggota) {
        ArrayList<String[]> list = new ArrayList<>();
        for (String[] t : daftarPeminjaman) {
            if (t[0].equals(idAnggota)) {
                if (!isBukuSudahDikembalikan(t[0], t[1], t[2])) {
                    list.add(t);
                }
            }
        }
        return list;
    }

    // Method helper untuk mencari anggota
    static String[] cariAnggota(String id) {
        for (String[] a : daftarAnggota) {
            if (a[0].equals(id)) {
                return a;
            }
        }
        return null;
    }

    // Method helper untuk mencari buku
    static String[] cariBuku(String kode) {
        for (String[] b : daftarBuku) {
            if (b[1].equals(kode)) {
                return b;
            }
        }
        return null;
    }

    // Method untuk mengecek apakah buku sedang dipinjam
    static boolean isBukuSedangDipinjam(String kodeBuku) {
        for (String[] t : daftarPeminjaman) {
            if (t[1].equals(kodeBuku)) {
                if (!isBukuSudahDikembalikan(t[0], t[1], t[2])) {
                    return true;
                }
            }
        }
        return false;
    }

    // Method untuk mengecek apakah buku sudah dikembalikan
    static boolean isBukuSudahDikembalikan(String idAnggota, String kodeBuku, String tanggalPinjam) {
        for (String[] x : daftarPengembalian) {
            if (x[1].equals(kodeBuku) && x[0].equals(idAnggota)) {
                LocalDate tglKembali = LocalDate.parse(x[2], formatter);
                LocalDate tglPinjam = LocalDate.parse(tanggalPinjam, formatter);
                if (tglKembali.isAfter(tglPinjam) || tglKembali.isEqual(tglPinjam)) {
                    return true;
                }
            }
        }
        return false;
    }

    // Method untuk menghitung jumlah buku yang sedang dipinjam oleh anggota
    static int hitungBukuDipinjam(String idAnggota) {
        int count = 0;
        for (String[] t : daftarPeminjaman) {
            if (t[0].equals(idAnggota)) {
                if (!isBukuSudahDikembalikan(t[0], t[1], t[2])) {
                    count++;
                }
            }
        }
        return count;
    }

    // SUB-MENU LAPORAN
    static void showLaporan() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- LAPORAN ---");
            System.out.println("1. Laporan Data Buku");
            System.out.println("2. Laporan Data Anggota");
            System.out.println("3. Laporan Transaksi Harian");
            System.out.println("4. Laporan buku yang sedang dipinjam");
            System.out.println("5. Laporan Peminjaman per Anggota");
            System.out.println("6. Laporan Keterlambatan");
            System.out.println("7. Jumlah Buku Dipinjam per Anggota");
            System.out.println("0. Kembali ke Menu Awal");
            System.out.print("Pilih menu: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    tampilkanSemuaBuku();
                    break;
                case "2":
                    tampilkanSemuaAnggota();
                    break;
                case "3":
                    laporanTransaksiHarian();
                    break;
                case "4":
                    laporanBukuDipinjam();
                    break;
                case "5":
                    laporanPeminjamanPerAnggota();
                    break;
                case "6":
                    laporanKeterlambatan();
                    break;
                case "7":
                    laporanJumlahBukuPerAnggota();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // Method untuk laporan jumlah buku dipinjam per anggota
    static void laporanJumlahBukuPerAnggota() {
        System.out.println("\n--- JUMLAH BUKU DIPINJAM PER ANGGOTA ---");
        System.out.printf("%-5s %-20s %-10s%n", "No", "Nama Anggota", "Jumlah Buku");
        System.out.println("--------------------------------------------------");
        int no = 1;
        for (String[] anggota : daftarAnggota) {
            int jumlah = hitungBukuDipinjam(anggota[0]);
            System.out.printf("%-5d %-20s %-10d%n", no, anggota[1], jumlah);
            no++;
        }
    }

    // Method untuk laporan peminjaman per anggota
    static void laporanPeminjamanPerAnggota() {
        System.out.println("\n--- LAPORAN PEMINJAMAN PER ANGGOTA ---");
        System.out.print("Masukkan ID Anggota: ");
        String idAnggota = scanner.nextLine();
        String[] anggota = cariAnggota(idAnggota);
        if (anggota == null) {
            System.out.println("Anggota tidak ditemukan!");
            return;
        }

        ArrayList<String[]> bukuDipinjam = cariBukuDipinjamAnggota(idAnggota);
        if (bukuDipinjam.isEmpty()) {
            System.out.println("Anggota dengan ID " + idAnggota + " tidak sedang meminjam buku apapun.");
            return;
        }

        System.out.printf("%-5s %-20s %-30s %-15s %-15s%n",
                "No", "Kode Buku", "Judul Buku", "Tgl Pinjam", "Tgl Harus Kembali");
        System.out.println(
                "--------------------------------------------------------------------------------------------------");
        int no = 1;
        for (String[] t : bukuDipinjam) {
            String[] buku = cariBuku(t[1]);
            String judulBuku = (buku != null) ? buku[0] : "Tidak Ditemukan";
            System.out.printf("%-5d %-20s %-30s %-15s %-15s%n",
                    no, t[1], judulBuku, t[2], t[4]);
            no++;
        }
    }

    // Method untuk laporan keterlambatan (semua anggota)
    static void laporanKeterlambatan() {
        System.out.println("\n--- LAPORAN KETERLAMBATAN PEMINJAMAN ---");
        ArrayList<String[]> dipinjam = new ArrayList<>();
        for (String[] t : daftarPeminjaman) {
            if (!isBukuSudahDikembalikan(t[0], t[1], t[2])) {
                dipinjam.add(t);
            }
        }

        if (dipinjam.isEmpty()) {
            System.out.println("Tidak ada buku yang sedang dipinjam.");
            return;
        }

        System.out.printf("%-5s %-15s %-20s %-30s %-15s %-15s %-15s%n",
                "No", "ID Anggota", "Kode Buku", "Judul Buku",
                "Tgl Harus Kembali", "Tgl Hari Ini", "Keterlambatan");
        System.out.println(
                "------------------------------------------------------------------------------------------------------------------");
        LocalDate hariIni = LocalDate.now();
        int no = 1;
        for (String[] t : dipinjam) {
            String[] b = cariBuku(t[1]);
            String judulBuku = (b != null) ? b[0] : "Tidak Ditemukan";
            LocalDate tanggalHarusKembali = LocalDate.parse(t[4], formatter);
            long selisihHari = ChronoUnit.DAYS.between(tanggalHarusKembali, hariIni);
            String keterlambatan;
            if (selisihHari > 0) {
                keterlambatan = selisihHari + " hari";
            } else if (selisihHari == 0) {
                keterlambatan = "Hari ini";
            } else {
                keterlambatan = "Belum jatuh tempo";
            }
            System.out.printf("%-5d %-15s %-20s %-30s %-15s %-15s %-15s%n",
                    no, t[0], t[1], judulBuku, t[4], hariIni.format(formatter), keterlambatan);
            no++;
        }
    }

    // Method untuk menampilkan semua buku
    static void tampilkanSemuaBuku() {
        System.out.println("\n--- LAPORAN DATA BUKU ---");
        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada data buku.");
        } else {
            System.out.printf("%-5s %-30s %-20s %-20s%n",
                    "No", "Judul Buku", "Kode Buku", "Pengarang");
            System.out.println("-------------------------------------------------------------------");
            int no = 1;
            for (String[] buku : daftarBuku) {
                System.out.printf("%-5d %-30s %-20s %-20s%n",
                        no, buku[0], buku[1], buku[2]);
                no++;
            }
        }
        System.out.println();
    }

    // Method untuk menampilkan semua anggota
    static void tampilkanSemuaAnggota() {
        System.out.println("\n--- LAPORAN DATA ANGGOTA ---");
        if (daftarAnggota.isEmpty()) {
            System.out.println("Belum ada data anggota.");
        } else {
            System.out.printf("%-5s %-20s %-30s%n",
                    "No", "ID Peminjam", "Nama Anggota");
            System.out.println("--------------------------------------------------");
            int no = 1;
            for (String[] anggota : daftarAnggota) {
                System.out.printf("%-5d %-20s %-30s%n",
                        no, anggota[0], anggota[1]);
                no++;
            }
        }
        System.out.println();
    }

    // Method untuk laporan transaksi harian
    static void laporanTransaksiHarian() {
        System.out.println("\n--- LAPORAN TRANSAKSI HARIAN ---");
        System.out.println("\n-- PEMINJAMAN --");
        if (daftarPeminjaman.isEmpty()) {
            System.out.println("Belum ada data peminjaman.");
        } else {
            System.out.printf("%-5s %-15s %-15s %-15s %-15s%n",
                    "No", "ID Anggota", "Kode Buku", "Tgl Pinjam", "Tgl Harus Kembali");
            int no = 1;
            for (String[] t : daftarPeminjaman) {
                System.out.printf("%-5d %-15s %-15s %-15s %-15s%n",
                        no, t[0], t[1], t[2], t[4]);
                no++;
            }
        }
        System.out.println("\n-- PENGEMBALIAN --");
        if (daftarPengembalian.isEmpty()) {
            System.out.println("Belum ada data pengembalian.");
        } else {
            System.out.printf("%-5s %-15s %-15s %-15s %-10s%n",
                    "No", "ID Anggota", "Kode Buku", "Tgl Kembali", "Denda");
            int no = 1;
            for (String[] t : daftarPengembalian) {
                System.out.printf("%-5d %-15s %-15s %-15s Rp%-10s%n",
                        no, t[0], t[1], t[2], t[3]);
                no++;
            }
        }
    }

    // Method untuk laporan buku yang sedang dipinjam
    static void laporanBukuDipinjam() {
        System.out.println("\n--- LAPORAN BUKU YANG SEDANG DIPINJAM ---");
        ArrayList<String[]> dipinjam = new ArrayList<>();

        for (String[] t : daftarPeminjaman) {
            if (!isBukuSudahDikembalikan(t[0], t[1], t[2])) {
                dipinjam.add(t);
            }
        }

        if (dipinjam.isEmpty()) {
            System.out.println("Tidak ada buku yang sedang dipinjam.");
            return;
        }

        System.out.printf("%-5s %-20s %-30s %-20s %-15s%n",
                "No", "Kode Buku", "Judul Buku", "Nama Peminjam", "Tgl Harus Kembali");
        System.out.println(
                "--------------------------------------------------------------------------------------------------");
        int no = 1;
        for (String[] t : dipinjam) {
            String[] b = cariBuku(t[1]);
            String[] a = cariAnggota(t[0]);
            String judulBuku = (b != null) ? b[0] : "Tidak Ditemukan";
            String namaPeminjam = (a != null) ? a[1] : "Tidak Ditemukan";

            System.out.printf("%-5d %-20s %-30s %-20s %-15s%n",
                    no, t[1], judulBuku, namaPeminjam, t[4]);
            no++;
        }
        System.out.println();
    }

    // Method untuk menampilkan buku yang tersedia (tidak sedang dipinjam)
    static void tampilkanBukuTersedia() {
        System.out.println("\n--- DAFTAR BUKU YANG TERSEDIA ---");
        boolean adaBukuTersedia = false;

        System.out.printf("%-5s %-30s %-20s %-20s%n",
                "No", "Judul Buku", "Kode Buku", "Pengarang");
        System.out.println("-------------------------------------------------------------------");

        int no = 1;
        for (String[] buku : daftarBuku) {
            if (!isBukuSedangDipinjam(buku[1])) {
                System.out.printf("%-5d %-30s %-20s %-20s%n",
                        no, buku[0], buku[1], buku[2]);
                no++;
                adaBukuTersedia = true;
            }
        }

        if (!adaBukuTersedia) {
            System.out.println("Tidak ada buku yang tersedia saat ini.");
        }
        System.out.println();
    }

    // SUB-MENU EDIT DATA
    static void showEditData() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- EDIT DATA ---");
            System.out.println("1. Edit Nama Buku");
            System.out.println("2. Edit Nama Anggota");
            System.out.println("3. Edit Nama Pengarang");
            System.out.println("0. Kembali ke Menu Awal");
            System.out.print("Pilih menu: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    editNamaBuku();
                    break;
                case "2":
                    editNamaAnggota();
                    break;
                case "3":
                    editNamaPengarang();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // Method untuk edit nama buku
    static void editNamaBuku() {
        System.out.println("\n--- EDIT NAMA BUKU ---");
        System.out.print("Masukkan kode buku yang ingin diedit: ");
        String kodeBuku = scanner.nextLine();
        String[] buku = cariBuku(kodeBuku);
        if (buku == null) {
            System.out.println("Buku tidak ditemukan!");
            return;
        }

        System.out.println("Buku ditemukan: " + buku[0]);
        System.out.print("Masukkan judul baru: ");
        String judulBaru = scanner.nextLine();
        buku[0] = judulBaru;
        System.out.println("Nama buku berhasil diubah menjadi: " + buku[0]);
    }

    // Method untuk edit nama anggota
    static void editNamaAnggota() {
        System.out.println("\n--- EDIT NAMA ANGGOTA ---");
        System.out.print("Masukkan ID anggota yang ingin diedit: ");
        String idAnggota = scanner.nextLine();
        String[] anggota = cariAnggota(idAnggota);
        if (anggota == null) {
            System.out.println("Anggota tidak ditemukan!");
            return;
        }

        System.out.println("Anggota ditemukan: " + anggota[1]);
        System.out.print("Masukkan nama baru: ");
        String namaBaru = scanner.nextLine();
        anggota[1] = namaBaru;
        System.out.println("Nama anggota berhasil diubah menjadi: " + anggota[1]);
    }

    // Method untuk edit nama pengarang
    static void editNamaPengarang() {
        System.out.println("\n--- EDIT NAMA PENGARANG ---");
        System.out.print("Masukkan kode buku yang ingin diedit pengarangnya: ");
        String kodeBuku = scanner.nextLine();
        String[] buku = cariBuku(kodeBuku);
        if (buku == null) {
            System.out.println("Buku tidak ditemukan!");
            return;
        }

        System.out.println("Pengarang saat ini: " + buku[2]);
        System.out.print("Masukkan nama pengarang baru: ");
        String pengarangBaru = scanner.nextLine();
        buku[2] = pengarangBaru;
        System.out.println("Nama pengarang berhasil diubah menjadi: " + buku[2]);
    }
}