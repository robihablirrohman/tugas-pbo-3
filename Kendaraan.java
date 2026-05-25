
package tugasinheritance;


public class Kendaraan {
 
    // Pastikan menggunakan protected agar bisa diakses oleh class Mobil
    protected String idKendaraan;
    protected String merk;
    protected String model;
    protected int tahunProduksi;
    protected double harga;

    // Constructor 1: Tanpa parameter
    public Kendaraan() {
        this.idKendaraan = "UNKNOWN";
        this.merk = "Unknown";
        this.model = "Unknown";
        this.tahunProduksi = 0;
        this.harga = 0.0;
    }

    // Constructor 2: 3 parameter
    public Kendaraan(String idKendaraan, String merk, String model) {
        this.idKendaraan = idKendaraan;
        this.merk = merk;
        this.model = model;
        this.tahunProduksi = 2020;
        this.harga = 100000000;
    }

    // Constructor 3: 5 parameter (Ini yang dicari oleh super di class Mobil)
    public Kendaraan(String idKendaraan, String merk, String model, int tahunProduksi, double harga) {
        this.idKendaraan = idKendaraan;
        this.merk = merk;
        this.model = model;
        this.tahunProduksi = tahunProduksi;
        this.harga = harga;
    }
    
    // Method CRUD
    public void createKendaraan() {
        String sql = "INSERT INTO kendaraan VALUES ('" + idKendaraan + "', '" + merk + "');";
        System.out.println("SQL Create: " + sql);
    }

    public String readKendaraan() {
        return "Detail: " + merk + " " + model;
    }

    public void updateHarga(double hargaBaru) {
        this.harga = hargaBaru;
        System.out.println("Harga diperbarui.");
    }

    public boolean deleteKendaraan() {
        System.out.println("Data dihapus.");
        return true; 
    }
}
    
    

