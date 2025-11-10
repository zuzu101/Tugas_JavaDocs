import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Class SistemAbsensiGaji adalah class utama yang mengelola sistem absensi dan gaji pegawai
 * Menyediakan menu CLI untuk operasi CRUD pegawai, absensi, dan perhitungan gaji
 * 
 * @author System
 * @version 1.0
 * @since 2025-11-10
 */
public class SistemAbsensiGaji {
    private static ArrayList<Pegawai> daftarPegawai = new ArrayList<>();
    private static ArrayList<Absensi> daftarAbsensi = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Method main sebagai entry point aplikasi
     * Menjalankan menu utama aplikasi
     * 
     * @param args Argumen command line (tidak digunakan)
     */
    public static void main(String[] args) {
        // Data dummy untuk testing
        initDataDummy();
        
        boolean running = true;
        while (running) {
            tampilkanMenu();
            int pilihan = inputAngka("Pilih menu: ");
            
            switch (pilihan) {
                case 1:
                    tambahPegawai();
                    break;
                case 2:
                    lihatDaftarPegawai();
                    break;
                case 3:
                    inputAbsensi();
                    break;
                case 4:
                    lihatDaftarAbsensi();
                    break;
                case 5:
                    hitungGajiPegawai();
                    break;
                case 6:
                    laporanGajiSemua();
                    break;
                case 0:
                    System.out.println("\nTerima kasih! Program selesai.");
                    running = false;
                    break;
                default:
                    System.out.println("\nPilihan tidak valid!");
            }
        }
        scanner.close();
    }
    
    /**
     * Menampilkan menu utama aplikasi
     */
    private static void tampilkanMenu() {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║   SISTEM ABSENSI DAN GAJI PEGAWAI         ║");
        System.out.println("╠═══════════════════════════════════════════╣");
        System.out.println("║ 1. Tambah Pegawai                         ║");
        System.out.println("║ 2. Lihat Daftar Pegawai                   ║");
        System.out.println("║ 3. Input Absensi                          ║");
        System.out.println("║ 4. Lihat Daftar Absensi                   ║");
        System.out.println("║ 5. Hitung Gaji Pegawai                    ║");
        System.out.println("║ 6. Laporan Gaji Semua Pegawai             ║");
        System.out.println("║ 0. Keluar                                 ║");
        System.out.println("╚═══════════════════════════════════════════╝");
    }
    
    /**
     * Inisialisasi data dummy untuk testing aplikasi
     */
    private static void initDataDummy() {
        daftarPegawai.add(new Pegawai("P001", "Budi Santoso", "Manager", 500000));
        daftarPegawai.add(new Pegawai("P002", "Siti Nurhaliza", "Staff", 300000));
        daftarPegawai.add(new Pegawai("P003", "Andi Wijaya", "Staff", 300000));
        
        daftarAbsensi.add(new Absensi("P001", LocalDate.of(2025, 11, 1), "Hadir"));
        daftarAbsensi.add(new Absensi("P001", LocalDate.of(2025, 11, 2), "Hadir"));
        daftarAbsensi.add(new Absensi("P002", LocalDate.of(2025, 11, 1), "Hadir"));
        daftarAbsensi.add(new Absensi("P002", LocalDate.of(2025, 11, 2), "Izin"));
    }
    
    /**
     * Menambahkan pegawai baru ke dalam sistem
     * Meminta input ID, nama, posisi, dan gaji per hari dari user
     */
    private static void tambahPegawai() {
        System.out.println("\n=== TAMBAH PEGAWAI BARU ===");
        System.out.print("ID Pegawai: ");
        String id = scanner.nextLine();
        
        // Cek duplikasi ID
        if (cariPegawai(id) != null) {
            System.out.println("Error: ID pegawai sudah ada!");
            return;
        }
        
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        System.out.print("Posisi: ");
        String posisi = scanner.nextLine();
        double gaji = inputDouble("Gaji per Hari: ");
        
        Pegawai pegawai = new Pegawai(id, nama, posisi, gaji);
        daftarPegawai.add(pegawai);
        System.out.println("\nPegawai berhasil ditambahkan!");
    }
    
    /**
     * Menampilkan daftar seluruh pegawai yang terdaftar
     */
    private static void lihatDaftarPegawai() {
        System.out.println("\n=== DAFTAR PEGAWAI ===");
        if (daftarPegawai.isEmpty()) {
            System.out.println("Belum ada data pegawai.");
            return;
        }
        
        System.out.println("─────────────────────────────────────────────────────────────────────");
        for (Pegawai p : daftarPegawai) {
            System.out.println(p);
        }
        System.out.println("─────────────────────────────────────────────────────────────────────");
        System.out.println("Total Pegawai: " + daftarPegawai.size());
    }
    
    /**
     * Melakukan input absensi untuk pegawai
     * Meminta input ID pegawai, tanggal, dan status kehadiran
     */
    private static void inputAbsensi() {
        System.out.println("\n=== INPUT ABSENSI ===");
        System.out.print("ID Pegawai: ");
        String id = scanner.nextLine();
        
        // Validasi pegawai
        Pegawai pegawai = cariPegawai(id);
        if (pegawai == null) {
            System.out.println("Error: Pegawai tidak ditemukan!");
            return;
        }
        
        System.out.println("Pegawai: " + pegawai.getNama());
        System.out.print("Tanggal (YYYY-MM-DD) [Enter untuk hari ini]: ");
        String inputTanggal = scanner.nextLine();
        LocalDate tanggal = inputTanggal.isEmpty() ? LocalDate.now() : LocalDate.parse(inputTanggal);
        
        System.out.println("\nStatus Kehadiran:");
        System.out.println("1. Hadir");
        System.out.println("2. Izin");
        System.out.println("3. Sakit");
        System.out.println("4. Alfa");
        int pilihan = inputAngka("Pilih status: ");
        
        String status;
        switch (pilihan) {
            case 1: status = "Hadir"; break;
            case 2: status = "Izin"; break;
            case 3: status = "Sakit"; break;
            case 4: status = "Alfa"; break;
            default:
                System.out.println("Pilihan tidak valid!");
                return;
        }
        
        Absensi absensi = new Absensi(id, tanggal, status);
        daftarAbsensi.add(absensi);
        System.out.println("\nAbsensi berhasil dicatat!");
    }
    
    /**
     * Menampilkan daftar seluruh absensi yang telah dicatat
     */
    private static void lihatDaftarAbsensi() {
        System.out.println("\n=== DAFTAR ABSENSI ===");
        if (daftarAbsensi.isEmpty()) {
            System.out.println("Belum ada data absensi.");
            return;
        }
        
        System.out.println("─────────────────────────────────────────────────────────────────────");
        for (Absensi a : daftarAbsensi) {
            Pegawai p = cariPegawai(a.getIdPegawai());
            System.out.println(a + " | Nama: " + (p != null ? p.getNama() : "-"));
        }
        System.out.println("─────────────────────────────────────────────────────────────────────");
        System.out.println("Total Absensi: " + daftarAbsensi.size());
    }
    
    /**
     * Menghitung dan menampilkan gaji pegawai berdasarkan jumlah kehadiran
     * Meminta input ID pegawai untuk menghitung total gaji
     */
    private static void hitungGajiPegawai() {
        System.out.println("\n=== HITUNG GAJI PEGAWAI ===");
        System.out.print("ID Pegawai: ");
        String id = scanner.nextLine();
        
        Pegawai pegawai = cariPegawai(id);
        if (pegawai == null) {
            System.out.println("Error: Pegawai tidak ditemukan!");
            return;
        }
        
        int jumlahHadir = hitungHariHadir(id);
        double totalGaji = pegawai.hitungGaji(jumlahHadir);
        
        System.out.println("\n─────────────────────────────────────────────────");
        System.out.println("Nama Pegawai   : " + pegawai.getNama());
        System.out.println("Posisi         : " + pegawai.getPosisi());
        System.out.println("Gaji per Hari  : Rp " + String.format("%,.0f", pegawai.getGajiPerHari()));
        System.out.println("Jumlah Hadir   : " + jumlahHadir + " hari");
        System.out.println("─────────────────────────────────────────────────");
        System.out.println("TOTAL GAJI     : Rp " + String.format("%,.0f", totalGaji));
        System.out.println("─────────────────────────────────────────────────");
    }
    
    /**
     * Menampilkan laporan gaji untuk seluruh pegawai
     * Menghitung dan menampilkan total gaji setiap pegawai beserta total keseluruhan
     */
    private static void laporanGajiSemua() {
        System.out.println("\n=== LAPORAN GAJI SEMUA PEGAWAI ===");
        if (daftarPegawai.isEmpty()) {
            System.out.println("Belum ada data pegawai.");
            return;
        }
        
        System.out.println("═══════════════════════════════════════════════════════════════════════════════");
        System.out.printf("%-10s %-20s %-15s %-10s %15s%n", "ID", "Nama", "Posisi", "Hari", "Total Gaji");
        System.out.println("───────────────────────────────────────────────────────────────────────────────");
        
        double grandTotal = 0;
        for (Pegawai p : daftarPegawai) {
            int jumlahHadir = hitungHariHadir(p.getId());
            double totalGaji = p.hitungGaji(jumlahHadir);
            grandTotal += totalGaji;
            
            System.out.printf("%-10s %-20s %-15s %-10d Rp %,13.0f%n", 
                p.getId(), p.getNama(), p.getPosisi(), jumlahHadir, totalGaji);
        }
        
        System.out.println("═══════════════════════════════════════════════════════════════════════════════");
        System.out.printf("%57s Rp %,13.0f%n", "GRAND TOTAL:", grandTotal);
        System.out.println("═══════════════════════════════════════════════════════════════════════════════");
    }
    
    /**
     * Mencari pegawai berdasarkan ID
     * 
     * @param id ID pegawai yang dicari
     * @return Objek Pegawai jika ditemukan, null jika tidak ditemukan
     */
    private static Pegawai cariPegawai(String id) {
        for (Pegawai p : daftarPegawai) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }
    
    /**
     * Menghitung jumlah hari kehadiran (status "Hadir") untuk pegawai tertentu
     * 
     * @param idPegawai ID pegawai yang akan dihitung kehadirannya
     * @return Jumlah hari kehadiran dengan status "Hadir"
     */
    private static int hitungHariHadir(String idPegawai) {
        int count = 0;
        for (Absensi a : daftarAbsensi) {
            if (a.getIdPegawai().equals(idPegawai) && a.getStatus().equals("Hadir")) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Helper method untuk input angka dengan validasi
     * Menangani error jika user memasukkan input yang bukan angka
     * 
     * @param prompt Pesan prompt untuk user
     * @return Angka yang diinput oleh user (integer)
     */
    private static int inputAngka(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int angka = Integer.parseInt(scanner.nextLine());
                return angka;
            } catch (NumberFormatException e) {
                System.out.println("Error: Masukkan angka yang valid!");
            }
        }
    }
    
    /**
     * Helper method untuk input angka desimal dengan validasi
     * Menangani error jika user memasukkan input yang bukan angka
     * 
     * @param prompt Pesan prompt untuk user
     * @return Angka yang diinput oleh user (double)
     */
    private static double inputDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double angka = Double.parseDouble(scanner.nextLine());
                return angka;
            } catch (NumberFormatException e) {
                System.out.println("Error: Masukkan angka yang valid!");
            }
        }
    }
}
