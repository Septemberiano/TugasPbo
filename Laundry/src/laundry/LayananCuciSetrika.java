/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundry;

/**
 *
 * @author adityaseptemberiano
 */
public class LayananCuciSetrika extends LayananLaundry {
        private static final double HARGA_PER_KG = 8_000; // lebih hemat dari beli satuan
 
    public LayananCuciSetrika() {
        super("Cuci + Setrika");
    }
 
    @Override
    public double hitungHarga(double beratKg) {
        return HARGA_PER_KG * beratKg;
    }

}
