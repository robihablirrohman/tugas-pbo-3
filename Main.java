
package tugasinheritance;


public class Main {
   

    public static void main(String[] args) {
        System.out.println("=== PART 1: MEMBUAT OBJEK DARI 3 CONSTRUCTOR PARENT ===");
        
        // 1. Objek dari Constructor 1 (Tanpa parameter / Default)
        Kendaraan k1 = new Kendaraan();
        System.out.println("Objek 1 (Default) berhasil dibuat.");
        
        // 2. Objek dari Constructor 2 (3 parameter)
        Kendaraan k2 = new Kendaraan("K002", "Toyota", "Avanza");
        System.out.println("Objek 2 (3 Parameter) berhasil dibuat.");
        
        // 3. Objek dari Constructor 3 (5 parameter)
        Kendaraan k3 = new Kendaraan("K003", "Honda", "Civic", 2022, 450000000.0);
        System.out.println("Objek 3 (5 Parameter) berhasil dibuat.\n");


        System.out.println("=== PART 2: MEMBUAT OBJEK CHILD CLASS (MOBIL) ===");
        
        // Membuat satu objek dari turunan class (Mobil) dengan 7 parameter
        Mobil mobilBaru = new Mobil("M001", "Hyundai", "Ioniq 5", 2024, 750000000.0, 5, "Listrik");
        System.out.println("Objek Mobil berhasil dibuat.\n");


        System.out.println("=== PART 3: JALANKAN SEMUA METHOD-NYA ===");
        
        // 1. Jalankan method CREATE (Simulasi SQL Insert)
        mobilBaru.createKendaraan();
        
        // 2. Jalankan method READ (Mengembalikan String info kendaraan)
        String infoMobil = mobilBaru.readKendaraan();
        System.out.println(infoMobil + "\n");
        
        // 3. Jalankan method UPDATE (Simulasi SQL Update harga)
        mobilBaru.updateHarga(720000000.0);
        
        // 4. Jalankan 2 method spesifik yang ada di class Mobil
        mobilBaru.bukaSunroof();
        mobilBaru.infoSpesifikMobil();
        
        // 5. Jalankan method DELETE (Simulasi SQL Delete)
        boolean statusHapus = mobilBaru.deleteKendaraan();
        System.out.println("Status Penghapusan dari Database: " + statusHapus);
    }
} 

