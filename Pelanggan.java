package laundrykita;

public class Pelanggan {
    private String idPelanggan; 
    private String nama;
    private String nomorTelepon;
    private static int counter = 1; // Untuk generate ID otomatis 

    public Pelanggan(String nama, String nomorTelepon) {
        this.idPelanggan = String.format("P%03d", counter++); // P001, P002... 
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
    }

    // Getter untuk nama
    public String getNama() {
        return nama;
    }

    // Getter untuk nomor telepon
    public String getTelepon() {
        return nomorTelepon;
    }
}