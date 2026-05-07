/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managementkaryawan;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author adityaseptemberiano
 */
public class EmployeeService {
    private List<Karyawan> semuaKaryawan;
    private List<Departemen> semuaDepartemen;
    private int counterKaryawan = 1;
    private int counterDepartemen = 1;
 
    public EmployeeService() {
        this.semuaKaryawan = new ArrayList<>();
        this.semuaDepartemen = new ArrayList<>();
    }
 
    // ─── KARYAWAN ───────────────────────────────────────────────
    public Karyawan tambahKaryawan(String nama, String posisi, double gaji) {
        String id = "KRY-" + String.format("%03d", counterKaryawan++);
        Karyawan k = new Karyawan(id, nama, posisi, gaji);
        semuaKaryawan.add(k);
        System.out.println("✅ Karyawan baru ditambahkan: " + k);
        return k;
    }
 
    public void updateGaji(String idKaryawan, double gajiBaru) {
        cariKaryawan(idKaryawan).ifPresentOrElse(k -> {
            k.setGaji(gajiBaru);
            System.out.println("Gaji " + k.getNama() + " diupdate ke Rp " + String.format("%.0f", gajiBaru));
        }, () -> System.out.println("⚠️  Karyawan tidak ditemukan."));
    }
 
    public void tampilkanSemuaKaryawan() {
        System.out.println("\n👥 === DAFTAR SEMUA KARYAWAN ===");
        if (semuaKaryawan.isEmpty()) System.out.println("   (Belum ada karyawan)");
        else semuaKaryawan.forEach(k -> System.out.println("   " + k));
    }
 
    public Optional<Karyawan> cariKaryawan(String id) {
        return semuaKaryawan.stream().filter(k -> k.getId().equals(id)).findFirst();
    }
 
    // ─── DEPARTEMEN ─────────────────────────────────────────────
    public Departemen tambahDepartemen(String nama) {
        String id = "DEP-" + String.format("%02d", counterDepartemen++);
        Departemen d = new Departemen(id, nama);
        semuaDepartemen.add(d);
        System.out.println("🏢 Departemen baru dibuat: " + nama + " (" + id + ")");
        return d;
    }
 
    public void assignKaryawanKeDepartemen(String idKaryawan, String idDepartemen) {
        Optional<Karyawan> karyawan = cariKaryawan(idKaryawan);
        Optional<Departemen> departemen = semuaDepartemen.stream()
                .filter(d -> d.getId().equals(idDepartemen)).findFirst();
 
        if (karyawan.isPresent() && departemen.isPresent()) {
            departemen.get().tambahKaryawan(karyawan.get());
        } else {
            System.out.println("⚠️  Karyawan atau Departemen tidak ditemukan.");
        }
    }
 
    public void tampilkanSemuaDepartemen() {
        System.out.println("\n🏢 === DAFTAR SEMUA DEPARTEMEN ===");
        if (semuaDepartemen.isEmpty()) System.out.println("   (Belum ada departemen)");
        else semuaDepartemen.forEach(Departemen::tampilkanKaryawan);
    }
 
    public List<Departemen> getSemuaDepartemen() { return semuaDepartemen; }
}
