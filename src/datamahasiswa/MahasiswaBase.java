/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datamahasiswa;

public abstract class MahasiswaBase {
    protected String nim;
    protected String nama;
    protected String alamat;
    protected int jumlahSks;
    
    public MahasiswaBase(String nim, String nama, String alamat, int jumlahSks) {
        this.nim = nim;
        this.nama = nama;
        this.alamat = alamat;
        this.jumlahSks = jumlahSks;
    }
    
    public abstract double hitungBiayaKuliah();
    
    // Getter standar
    public int getJumlahSks() { return jumlahSks; }
    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
}
