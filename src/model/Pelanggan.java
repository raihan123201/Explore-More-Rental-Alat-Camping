package model;

public class Pelanggan {
    // Atribut sesuai dengan kolom di tbl_pelanggan
    private String idPelanggan;
    private String namaPelanggan;
    private String noHp;

    // Constructor kosong (pilihan)
    public Pelanggan() {
    }

    // Constructor dengan parameter
    public Pelanggan(String idPelanggan, String namaPelanggan, String noHp) {
        this.idPelanggan = idPelanggan;
        this.namaPelanggan = namaPelanggan;
        this.noHp = noHp;
    }

    // Getter dan Setter Utama
    public String getIdPelanggan() {
        return idPelanggan;
    }

    public void setIdPelanggan(String idPelanggan) {
        this.idPelanggan = idPelanggan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    // PERBAIKAN: Mengubah return type menjadi String dan menghapus throw UnsupportedOperationException
    public String getNama() {
        return namaPelanggan;
    }

    // PERBAIKAN: Menghubungkan langsung ke atribut namaPelanggan dan menghapus throw UnsupportedOperationException
    public void setNama(String nama) {
        this.namaPelanggan = nama;
    }
}