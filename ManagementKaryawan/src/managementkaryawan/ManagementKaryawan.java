/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package managementkaryawan;

/**
 *
 * @author adityaseptemberiano
 */
public class ManagementKaryawan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                System.out.println("╔══════════════════════════════════════╗");
                System.out.println("║   SISTEM MANAJEMEN KARYAWAN - PT RAJA║");
                System.out.println("╚══════════════════════════════════════╝\n");
 
        // Dependency Injection: Main menggunakan EmployeeService
        EmployeeService service = new EmployeeService();
 
        // Buat Departemen
        Departemen teknologi = service.tambahDepartemen("Teknologi Informasi");
        Departemen keuangan  = service.tambahDepartemen("Keuangan");
        Departemen hr        = service.tambahDepartemen("Human Resources");
 
        System.out.println();
 
        // Tambah Karyawan
        Karyawan andi  = service.tambahKaryawan("Andi Pratama", "Software Engineer", 8_500_000);
        Karyawan budi  = service.tambahKaryawan("Budi Santoso", "Backend Developer", 9_000_000);
        Karyawan citra = service.tambahKaryawan("Citra Dewi", "Akuntan", 7_500_000);
        Karyawan dina  = service.tambahKaryawan("Dina Rahayu", "HR Manager", 8_000_000);
        Karyawan evan  = service.tambahKaryawan("Evan Kurniawan", "DevOps Engineer", 10_000_000);
 
        System.out.println();
 
        // Assign ke Departemen
        service.assignKaryawanKeDepartemen(andi.getId(), teknologi.getId());
        service.assignKaryawanKeDepartemen(budi.getId(), teknologi.getId());
        service.assignKaryawanKeDepartemen(evan.getId(), teknologi.getId());
        service.assignKaryawanKeDepartemen(citra.getId(), keuangan.getId());
        service.assignKaryawanKeDepartemen(dina.getId(), hr.getId());
 
        // Tampilkan semua karyawan
        service.tampilkanSemuaKaryawan();
 
        // Tampilkan per departemen
        service.tampilkanSemuaDepartemen();
 
        // Update gaji
        System.out.println("\n--- Update Gaji ---");
        service.updateGaji(andi.getId(), 9_500_000);
        service.updateGaji(evan.getId(), 11_000_000);
 
        // Hapus karyawan dari departemen
        System.out.println("\n--- Hapus Karyawan dari Departemen ---");
        teknologi.hapusKaryawan(budi.getId());
 
        // Tampilkan akhir
        service.tampilkanSemuaDepartemen();
 
        System.out.println("\nSistem Manajemen Karyawan selesai dijalankan.");
    
    }
    
}
