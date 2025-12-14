/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datamahasiswa;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class KoneksiDB {
    private static final String URL = "jdbc:postgresql://localhost:5435/DataMahasiswa";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1234";
    
    private static Connection koneksi;
    
    public static Connection getKoneksi() {
        if (koneksi == null) {
            try {
                // 1. Daftarkan driver JDBC
                Class.forName("org.postgresql.Driver");
                
                // 2. Buat koneksi ke database
                koneksi = DriverManager.getConnection(URL, USER, PASSWORD);
                
                Logger.getLogger(KoneksiDB.class.getName())
                        .info("Koneksi ke database berhasil!");
                
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(KoneksiDB.class.getName())
                        .log(Level.SEVERE, "Driver PostgreSQL tidak ditemukan!", ex);
            } catch (SQLException ex) {
                Logger.getLogger(KoneksiDB.class.getName())
                        .log(Level.SEVERE, "Koneksi ke database gagal!", ex);
            }
        }
        return koneksi;
    }
    
    public static void main(String[] args) {
        Connection tesKoneksi = KoneksiDB.getKoneksi();
        
        if (tesKoneksi != null) {
            System.out.println("Tes koneksi berhasil.");
        } else {
            System.out.println("Tes koneksi GAGAL.");
        }
    }
}
