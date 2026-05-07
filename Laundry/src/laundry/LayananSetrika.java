/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundry;

/**
 *
 * @author adityaseptemberiano
 */
public class LayananSetrika extends LayananLaundry {
        private static final double HARGA_PER_KG = 4_000;
 
    public LayananSetrika() {
        super("Setrika");
    }
 
    @Override
    public double hitungHarga(double beratKg) {
        return HARGA_PER_KG * beratKg;
    }

}
