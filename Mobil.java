
package tugasinheritance;

public class Mobil extends Kendaraan {
    // Tambahkan 2 atribut baru
    private int jumlahPintu;
    private String jenisBahanBakar;

    // Constructor untuk anak class
    public Mobil(String idKendaraan, String merk, String model, int tahunProduksi, double harga, int jumlahPintu, String jenisBahanBakar) {
        super(idKendaraan, merk, model, tahunProduksi, harga); // Memanggil constructor parent
        this.jumlahPintu = jumlahPintu;
        this.jenisBahanBakar = jenisBahanBakar;
    }

    // Tambahkan 2 method baru
    public void bukaSunroof() {
        System.out.println("Mobil " + merk + " " + model + " sedang membuka sunroof... Bzzzt.");
    }

    public void infoSpesifikMobil() {
        System.out.println("Spesifikasi Tambahan Mobil -> Jumlah Pintu: " + jumlahPintu + ", Bahan Bakar: " + jenisBahanBakar + "\n");
    }
}   

