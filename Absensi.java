import java.time.LocalDate;

/**
 * Class Absensi merepresentasikan data kehadiran pegawai
 * Menyimpan informasi tanggal, ID pegawai, dan status kehadiran
 * 
 * @author System
 * @version 1.0
 * @since 2025-11-10
 */
public class Absensi {
    private String idPegawai;
    private LocalDate tanggal;
    private String status; // Hadir, Izin, Sakit, Alfa
    
    /**
     * Konstruktor untuk membuat objek Absensi baru
     * 
     * @param idPegawai ID pegawai yang melakukan absensi
     * @param tanggal Tanggal absensi
     * @param status Status kehadiran (Hadir/Izin/Sakit/Alfa)
     */
    public Absensi(String idPegawai, LocalDate tanggal, String status) {
        this.idPegawai = idPegawai;
        this.tanggal = tanggal;
        this.status = status;
    }
    
    /**
     * Mendapatkan ID pegawai
     * 
     * @return ID pegawai
     */
    public String getIdPegawai() {
        return idPegawai;
    }
    
    /**
     * Mengatur ID pegawai
     * 
     * @param idPegawai ID pegawai yang baru
     */
    public void setIdPegawai(String idPegawai) {
        this.idPegawai = idPegawai;
    }
    
    /**
     * Mendapatkan tanggal absensi
     * 
     * @return Tanggal absensi
     */
    public LocalDate getTanggal() {
        return tanggal;
    }
    
    /**
     * Mengatur tanggal absensi
     * 
     * @param tanggal Tanggal absensi yang baru
     */
    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }
    
    /**
     * Mendapatkan status kehadiran
     * 
     * @return Status kehadiran (Hadir/Izin/Sakit/Alfa)
     */
    public String getStatus() {
        return status;
    }
    
    /**
     * Mengatur status kehadiran
     * 
     * @param status Status kehadiran yang baru
     */
    public void setStatus(String status) {
        this.status = status;
    }
    
    /**
     * Menampilkan informasi absensi dalam format string
     * 
     * @return String berisi informasi lengkap absensi
     */
    @Override
    public String toString() {
        return "ID Pegawai: " + idPegawai + " | Tanggal: " + tanggal + " | Status: " + status;
    }
}
