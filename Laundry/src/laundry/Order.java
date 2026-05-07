/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundry;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author adityaseptemberiano
 */
public class Order {
        private String orderId;
    private String namaPelanggan;
    private String status;
    private List<DetailLayanan> detailLayanans; // Composition
 
    public Order(String orderId, String namaPelanggan) {
        this.orderId = orderId;
        this.namaPelanggan = namaPelanggan;
        this.status = "MENUNGGU";
        this.detailLayanans = new ArrayList<>(); // dibuat bersama Order
    }
 
    // Order yang membuat DetailLayanan (Composition - bukan dari luar)
    public void tambahLayanan(LayananLaundry layanan, double beratKg) {
        detailLayanans.add(new DetailLayanan(layanan, beratKg));
    }
 
    public double hitungTotal() {
        return detailLayanans.stream().mapToDouble(DetailLayanan::getSubtotal).sum();
    }
 
    public void setStatus(String status) { this.status = status; }
    public String getOrderId() { return orderId; }
    public String getNamaPelanggan() { return namaPelanggan; }
    public String getStatus() { return status; }
 
    public void cetakStruk() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│         STRUK ORDER LAUNDRY         │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.printf("│ Order ID   : %-22s │%n", orderId);
        System.out.printf("│ Pelanggan  : %-22s │%n", namaPelanggan);
        System.out.printf("│ Status     : %-22s │%n", status);
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│ Detail Layanan:                     │");
        detailLayanans.forEach(d -> System.out.println("│" + d + " │"));
        System.out.println("├─────────────────────────────────────┤");
        System.out.printf("│ TOTAL      : Rp %-19.0f │%n", hitungTotal());
        System.out.println("└─────────────────────────────────────┘");
    }
}
