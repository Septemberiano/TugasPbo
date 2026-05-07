/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundry;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author adityaseptemberiano
 */
public class LaundryService {
        private List<Order> daftarOrder;
    private int counter = 1;
 
    public LaundryService() {
        this.daftarOrder = new ArrayList<>();
    }
 
    public Order buatOrder(String namaPelanggan) {
        String id = "LDR-" + String.format("%04d", counter++);
        Order order = new Order(id, namaPelanggan);
        daftarOrder.add(order);
        System.out.println(" Order baru dibuat untuk: " + namaPelanggan + " | ID: " + id);
        return order;
    }
 
    public void prosesOrder(String orderId) {
        cariOrder(orderId).ifPresentOrElse(o -> {
            o.setStatus("DIPROSES");
            System.out.println("🔄 Order " + orderId + " sedang diproses...");
        }, () -> System.out.println(" Order tidak ditemukan."));
    }
 
    public void selesaikanOrder(String orderId) {
        cariOrder(orderId).ifPresentOrElse(o -> {
            o.setStatus("SELESAI");
            System.out.println(" Order " + orderId + " selesai!");
        }, () -> System.out.println(" Order tidak ditemukan."));
    }
 
    public void tampilkanSemuaOrder() {
        System.out.println("\n === DAFTAR SEMUA ORDER ===");
        if (daftarOrder.isEmpty()) System.out.println("   (Belum ada order)");
        else daftarOrder.forEach(Order::cetakStruk);
    }
 
    private Optional<Order> cariOrder(String id) {
        return daftarOrder.stream().filter(o -> o.getOrderId().equals(id)).findFirst();
    }

}
