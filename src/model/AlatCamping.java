package model;

public class AlatCamping {
    // 1. Atribut/Variabel
    private String idAlat;
    private String namaAlat;
    private int hargaSewa;
    private int stok;

    // 2. Constructor dengan parameter
    public AlatCamping(String idAlat, String namaAlat, int hargaSewa, int stok) {
        this.idAlat = idAlat;
        this.namaAlat = namaAlat;
        this.hargaSewa = hargaSewa;
        this.stok = stok;
    }

    // PERBAIKAN: Hapus baris throw UnsupportedOperationException agar constructor ini aman digunakan
    public AlatCamping() {
    }

    // 3. Getter dan Setter (Untuk mengambil dan mengubah data)
    public String getIdAlat() {
        return idAlat;
    }

    public void setIdAlat(String idAlat) {
        this.idAlat = idAlat;
    }

    public String getNamaAlat() {
        return namaAlat;
    }

    public void setNamaAlat(String namaAlat) {
        this.namaAlat = namaAlat;
    }

    public int getHargaSewa() {
        return hargaSewa;
    }

    public void setHargaSewa(int hargaSewa) {
        this.hargaSewa = hargaSewa;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
}