package model;

public class Transaksi {
    // Atribut utama transaksi
    private String idTransaksi;
    private Pelanggan pelanggan; // Menghubungkan langsung ke objek Pelanggan
    private AlatCamping alat;    // Menghubungkan langsung ke objek AlatCamping
    private int durasi;
    private int totalBayar;
    private String status;       // Atribut status untuk persetujuan sewa

    // Constructor kosong
    public Transaksi() {
    }

    // Constructor dengan parameter
    public Transaksi(String idTransaksi, Pelanggan pelanggan, AlatCamping alat, int durasi, int totalBayar, String status) {
        this.idTransaksi = idTransaksi;
        this.pelanggan = pelanggan;
        this.alat = alat;
        this.durasi = durasi;
        this.totalBayar = totalBayar;
        this.status = status;
    }

    // Getter dan Setter Utama
    public String getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    public AlatCamping getAlat() {
        return alat;
    }

    public void setAlat(AlatCamping alat) {
        this.alat = alat;
    }

    public int getDurasi() {
        return durasi;
    }

    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }

    public int getTotalBayar() {
        return totalBayar;
    }

    public void setTotalBayar(int totalBayar) {
        this.totalBayar = totalBayar;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // =========================================================================
    // PERBAIKAN: Fungsi pembantu (helper) agar kompatibel dengan kode lama/lama 
    // tanpa merusak struktur objek OOP utama & bebas dari Unsupported Exception
    // =========================================================================

    public String getIdPelanggan() {
        if (this.pelanggan != null) {
            return this.pelanggan.getIdPelanggan();
        }
        return null;
    }

    public void setIdPelanggan(String idPelanggan) {
        if (this.pelanggan == null) {
            this.pelanggan = new Pelanggan();
        }
        this.pelanggan.setIdPelanggan(idPelanggan);
    }

    public void setIdAlat(String idAlat) {
        if (this.alat == null) {
            this.alat = new AlatCamping();
        }
        this.alat.setIdAlat(idAlat);
    }

    public void setTotalHarga(int totalHarga) {
        this.totalBayar = totalHarga;
    }
}