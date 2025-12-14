/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datamahasiswa;

/**
 *
 * @author imamh
 */
public class MahasiswaInternasional extends MahasiswaBase {
    
    public MahasiswaInternasional(String nim, String nama, String alamat, int jumlahSks) {
        super(nim, nama, alamat, jumlahSks);
    }
    
    @Override
    public double hitungBiayaKuliah() {
        return (this.jumlahSks * 300000) + 5000000;
    }
}
