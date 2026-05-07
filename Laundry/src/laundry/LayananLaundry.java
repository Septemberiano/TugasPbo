/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundry;

/**
 *
 * @author adityaseptemberiano
 */
public  abstract class LayananLaundry {
        private String namaLayanan;
 
    public LayananLaundry(String namaLayanan) {
        this.namaLayanan = namaLayanan;
    }
 
    public String getNamaLayanan() { return namaLayanan; }
 
    // Polymorphism: setiap layanan hitung harga berbeda
    public abstract double hitungHarga(double beratKg);
 
    @Override
    public String toString() {
        return namaLayanan;
    }
}
