package controller;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Pelanggan;
import model.Transaksi;
import javax.swing.JOptionPane;

public class RentalService {
    
    public void prosesSewaBaru(Pelanggan pelanggan, Transaksi transaksi) {
        try {
            Connection c = Koneksi.getKoneksi();
            
            // 1. Cek dulu apakah ID Pelanggan sudah ada di database atau belum
            boolean pelangganExist = false;
            String sqlCekPel = "SELECT id_pelanggan FROM tbl_pelanggan WHERE id_pelanggan = ?";
            PreparedStatement pCekPel = c.prepareStatement(sqlCekPel);
            pCekPel.setString(1, pelanggan.getIdPelanggan());
            ResultSet rCekPel = pCekPel.executeQuery();
            if (rCekPel.next()) {
                pelangganExist = true;
            }
            rCekPel.close();
            pCekPel.close();
            
            // Jika BELUM terdaftar, baru lakukan INSERT pelanggan baru
            if (!pelangganExist) {
                String sqlPelanggan = "INSERT INTO tbl_pelanggan (id_pelanggan, nama_pelanggan, no_hp) VALUES (?, ?, ?)";
                PreparedStatement pPel = c.prepareStatement(sqlPelanggan);
                pPel.setString(1, pelanggan.getIdPelanggan());
                pPel.setString(2, pelanggan.getNamaPelanggan());
                pPel.setString(3, pelanggan.getNoHp());
                pPel.executeUpdate();
                pPel.close();
            }
            
            // 2. Simpan data transaksi ke tbl_transaksi
            String sqlTransaksi = "INSERT INTO tbl_transaksi (id_transaksi, id_pelanggan, id_alat, durasi, total_bayar) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pTran = c.prepareStatement(sqlTransaksi);
            pTran.setString(1, transaksi.getIdTransaksi());
            pTran.setString(2, transaksi.getPelanggan().getIdPelanggan());
            pTran.setString(3, transaksi.getAlat().getIdAlat());
            pTran.setInt(4, transaksi.getDurasi());
            pTran.setInt(5, transaksi.getTotalBayar());
            pTran.executeUpdate();
            pTran.close();
            
            // 3. Ambil stok lama alat camping untuk dikurangi
            int stokLama = 0;
            String sqlCekStok = "SELECT stok FROM tbl_alat WHERE id_alat = ?";
            PreparedStatement pCek = c.prepareStatement(sqlCekStok);
            pCek.setString(1, transaksi.getAlat().getIdAlat());
            ResultSet rCek = pCek.executeQuery();
            if (rCek.next()) {
                stokLama = rCek.getInt("stok");
            }
            rCek.close();
            pCek.close();
            
            // 4. Update kurangi stok di tbl_alat
            String sqlUpdateStok = "UPDATE tbl_alat SET stok = ? WHERE id_alat = ?";
            PreparedStatement pUp = c.prepareStatement(sqlUpdateStok);
            pUp.setInt(1, stokLama - 1);
            pUp.setString(2, transaksi.getAlat().getIdAlat());
            pUp.executeUpdate();
            pUp.close();
            
            JOptionPane.showMessageDialog(null, "Transaksi Berhasil Disimpan ke Database!");
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal memproses transaksi di Service: " + e.getMessage());
        }
    }
} 