/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datamahasiswa;

public class MahasiswaBeasiswa extends MahasiswaBase {
    
    public MahasiswaBeasiswa(String nim, String nama, String alamat, int jumlahSks) {
        super(nim, nama, alamat, jumlahSks);
    }
    
    @Override
    public double hitungBiayaKuliah() {
        return (this.jumlahSks * 150000) * 0.5;
    }
}
