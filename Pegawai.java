/**
 * Class Pegawai merepresentasikan data pegawai dalam sistem
 * Menyimpan informasi seperti ID, nama, posisi, dan gaji per hari
 * 
 * @author System
 * @version 1.0
 * @since 2025-11-10
 */
public class Pegawai {
    private String id;
    private String nama;
    private String posisi;
    private double gajiPerHari;
    
    /**
     * Konstruktor untuk membuat objek Pegawai baru
     * 
     * @param id ID unik pegawai
     * @param nama Nama lengkap pegawai
     * @param posisi Posisi/jabatan pegawai
     * @param gajiPerHari Gaji per hari pegawai dalam rupiah
     */
    public Pegawai(String id, String nama, String posisi, double gajiPerHari) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.gajiPerHari = gajiPerHari;
    }
    
    /**
     * Mendapatkan ID pegawai
     * 
     * @return ID pegawai
     */
    public String getId() {
        return id;
    }
    
    /**
     * Mengatur ID pegawai
     * 
     * @param id ID pegawai yang baru
     */
    public void setId(String id) {
        this.id = id;
    }
    
    /**
     * Mendapatkan nama pegawai
     * 
     * @return Nama pegawai
     */
    public String getNama() {
        return nama;
    }
    
    /**
     * Mengatur nama pegawai
     * 
     * @param nama Nama pegawai yang baru
     */
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    /**
     * Mendapatkan posisi pegawai
     * 
     * @return Posisi/jabatan pegawai
     */
    public String getPosisi() {
        return posisi;
    }
    
    /**
     * Mengatur posisi pegawai
     * 
     * @param posisi Posisi/jabatan pegawai yang baru
     */
    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }
    
    /**
     * Mendapatkan gaji per hari pegawai
     * 
     * @return Gaji per hari dalam rupiah
     */
    public double getGajiPerHari() {
        return gajiPerHari;
    }
    
    /**
     * Mengatur gaji per hari pegawai
     * 
     * @param gajiPerHari Gaji per hari yang baru dalam rupiah
     */
    public void setGajiPerHari(double gajiPerHari) {
        this.gajiPerHari = gajiPerHari;
    }
    
    /**
     * Menghitung total gaji berdasarkan jumlah hari kehadiran
     * 
     * @param jumlahHari Jumlah hari kehadiran pegawai
     * @return Total gaji yang diterima dalam rupiah
     */
    public double hitungGaji(int jumlahHari) {
        return gajiPerHari * jumlahHari;
    }
    
    /**
     * Menampilkan informasi pegawai dalam format string
     * 
     * @return String berisi informasi lengkap pegawai
     */
    @Override
    public String toString() {
        return "ID: " + id + " | Nama: " + nama + " | Posisi: " + posisi + " | Gaji/Hari: Rp " + gajiPerHari;
    }
}
