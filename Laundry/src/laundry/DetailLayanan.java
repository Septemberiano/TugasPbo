/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundry;
/**
 *
 * @author adityaseptemberiano
 */
public class DetailLayanan {
    private LayananLaundry layanan; // DIP: depend on abstraction
    private double beratKg;
 
    public DetailLayanan(LayananLaundry layanan, double beratKg) {
        this.layanan = layanan;
        this.beratKg = beratKg;
    }
 
    public LayananLaundry getLayanan() { return layanan; }
    public double getBeratKg() { return beratKg; }
 
    // Polymorphism: harga dihitung sesuai jenis layanan
    public double getSubtotal() {
        return layanan.hitungHarga(beratKg);
    }
 
    @Override
    public String toString() {
        return String.format("  %-20s | %.1f kg | Rp %.0f",
                layanan.getNamaLayanan(), beratKg, getSubtotal());
    }
}
