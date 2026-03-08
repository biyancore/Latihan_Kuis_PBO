package laundrykita;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws DataPaketTidakValidException {

        Scanner input = new Scanner(System.in);

        ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();
        ArrayList<PaketCuci> daftarPaket = new ArrayList<>();

        int pilihan;

        do {
            System.out.println("\n=== SISTEM MANAJEMEN LAUNDRY - LaundryKita ===");
            System.out.println("1. Tambah Pesanan");
            System.out.println("2. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                try{
                System.out.println("\n--- Data Pelanggan ---");
                System.out.print("Nama           : ");
                String nama = input.nextLine();

                System.out.print("Nomor Telepon  : ");
                String telepon = input.nextLine();
                if (!telepon.matches("[0-9]+")) {
                    throw new DataPaketTidakValidException("Nomor telepon hanya boleh berisi angka!");
                }

                Pelanggan pelanggan = new Pelanggan(nama, telepon);
                daftarPelanggan.add(pelanggan);

                System.out.println("\n--- Data Paket ---");
                System.out.print("Harga Dasar    : ");
                double hargaDasar = input.nextDouble();
                input.nextLine();

                System.out.print("Jenis Paket (1. Regular / 2. Express) : ");
                int jenis = input.nextInt();
                input.nextLine();

                PaketCuci paket;
                if (jenis == 1) {
                    paket = new CuciReguler(hargaDasar);
                } else {
                    paket = new CuciExpress(hargaDasar);
                }
                daftarPaket.add(paket);

                System.out.println("[OK] Pesanan berhasil ditambahkan!");
                }catch (DataPaketTidakValidException e) {
                    System.out.println("[ERROR] " + e.getMessage()); 
                }
            }
                

        } while (pilihan != 2);

        // Tampilkan rekap pesanan
        System.out.println("\n=========== REKAP PESANAN ===========");
        for (int i = 0; i < daftarPelanggan.size(); i++) {
            Pelanggan p = daftarPelanggan.get(i);
            PaketCuci c = daftarPaket.get(i);

            System.out.println("Pelanggan : " + p.getNama());
            System.out.println("Paket     : " + c.getNamaPaket());
            System.out.println("Total     : Rp " + String.format("%,.0f", c.hitungTotalBiaya()));

            if (c instanceof CuciExpress) {
                System.out.println("Antar     : Layanan Antar-Jemput Gratis LaundryKita");
            } else {
                System.out.println("Antar     : -");
            }
            System.out.println("-------------------------------------");
        }
        System.out.println("=====================================");

        input.close();
    }
}