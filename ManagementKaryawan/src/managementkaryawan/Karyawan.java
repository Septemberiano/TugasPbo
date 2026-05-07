/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managementkaryawan;

/**
 *
 * @author adityaseptemberiano
 */
public class Karyawan {
        private String id;
    private String nama;
    private String posisi;
    private double gaji;
 
    public Karyawan(String id, String nama, String posisi, double gaji) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.gaji = gaji;
    }
 
  
    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getPosisi() { return posisi; }
    public double getGaji() { return gaji; }
 
 
    public void setNama(String nama) { this.nama = nama; }
    public void setPosisi(String posisi) { this.posisi = posisi; }
    public void setGaji(double gaji) { this.gaji = gaji; }
 
    @Override
    public String toString() {
        return String.format("[%s] %s | Posisi: %s | Gaji: Rp %.0f", id, nama, posisi, gaji);
    }
}
