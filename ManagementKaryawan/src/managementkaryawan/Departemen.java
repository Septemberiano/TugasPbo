/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managementkaryawan;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author adityaseptemberiano
 */
public class Departemen {
    private String id;
    private String nama;
    private List<Karyawan> daftarKaryawan;
 
    public Departemen(String id, String nama) {
        this.id = id;
        this.nama = nama;
        this.daftarKaryawan = new ArrayList<>();
    }
 
    public void tambahKaryawan(Karyawan k) {
        daftarKaryawan.add(k);
        System.out.println("Karyawan" + k.getNama() + "' ditambahkan ke departemen " + nama);
    }
 
    public void hapusKaryawan(String idKaryawan) {
        boolean dihapus = daftarKaryawan.removeIf(k -> k.getId().equals(idKaryawan));
        if (dihapus) System.out.println(" Karyawan dengan ID " + idKaryawan + " dihapus dari departemen " + nama);
        else System.out.println(" Karyawan tidak ditemukan.");
    }
 
    public List<Karyawan> getDaftarKaryawan() { return daftarKaryawan; }
    public String getId() { return id; }
    public String getNama() { return nama; }
 
    public void tampilkanKaryawan() {
        System.out.println("\n📂 Departemen: " + nama);
        if (daftarKaryawan.isEmpty()) {
            System.out.println("   (Belum ada karyawan)");
        } else {
            daftarKaryawan.forEach(k -> System.out.println("   " + k));
        }
    }
}
