/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package laundry;

/**
 *
 * @author adityaseptemberiano
 */
public class Laundry {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   SISTEM PEMESANAN LAUNDRY - S10     ║");
        System.out.println("╚══════════════════════════════════════╝\n");
 
        // DIP: LaundryService bergantung pada abstraksi LayananLaundry
        LaundryService laundryService = new LaundryService();
 
        // Instansiasi layanan (bisa ditambah jenis baru tanpa ubah Order/Service = OCP)
        LayananLaundry cuci        = new LayananCuci();
        LayananLaundry setrika     = new LayananSetrika();
        LayananLaundry cuciSetrika = new LayananCuciSetrika();
 
        // ─── ORDER 1: Ani ───────────────────────────────────────
        Order order1 = laundryService.buatOrder("Ani Suryani");
        order1.tambahLayanan(cuci, 3.5);
        order1.tambahLayanan(setrika, 2.0);
 
        // ─── ORDER 2: Budi ──────────────────────────────────────
        Order order2 = laundryService.buatOrder("Budi Hartono");
        order2.tambahLayanan(cuciSetrika, 5.0);
 
        // ─── ORDER 3: Citra ─────────────────────────────────────
        Order order3 = laundryService.buatOrder("Citra Lestari");
        order3.tambahLayanan(cuci, 2.0);
        order3.tambahLayanan(cuciSetrika, 1.5);
 
        System.out.println();
 
        // Update status
        laundryService.prosesOrder(order1.getOrderId());
        laundryService.selesaikanOrder(order1.getOrderId());
        laundryService.prosesOrder(order2.getOrderId());
 
        // Tampilkan semua order dengan struk
        laundryService.tampilkanSemuaOrder();
 
        System.out.println("\n✅ Sistem Pemesanan Laundry selesai dijalankan.");
    }
    
}
