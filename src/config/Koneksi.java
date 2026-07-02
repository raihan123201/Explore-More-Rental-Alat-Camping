package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {

    private static Connection koneksi;

    public static Connection getKoneksi() {
        try {
            // Pengecekan dobel: jika koneksi belum ada ATAU koneksi sudah tertutup/putus
            if (koneksi == null || koneksi.isClosed()) {
                try {
                    // URL database XAMPP kamu
                    String url = "jdbc:mysql://localhost:3306/db_explore_more";
                    String user = "root"; 
                    String password = ""; 

                    // Registrasi driver secara eksplisit (Penting untuk JDK 1.8 / Driver lama)
                    Class.forName("com.mysql.jdbc.Driver");
                    
                    // Membuat koneksi ke MySQL
                    koneksi = DriverManager.getConnection(url, user, password);
                    System.out.println("Koneksi Database Berhasil!");
                } catch (ClassNotFoundException e) {
                    JOptionPane.showMessageDialog(null, "Driver MySQL tidak ditemukan! Pastikan MySQL JDBC Driver sudah ditambahkan di Libraries.");
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + e.getMessage());
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error saat mengecek status koneksi: " + ex.getMessage());
        }
        return koneksi;
    }

    // Metode main untuk ngetes koneksi secara mandiri (Klik kanan > Run File)
    public static void main(String[] args) {
        getKoneksi();
    }
}