package laundrykita;

public class CuciExpress extends PaketCuci implements LayananAntarJemput {

    public CuciExpress(double hargaDasar) throws DataPaketTidakValidException {
        super("Cuci Express", hargaDasar);
    }

    @Override
    public double hitungTotalBiaya() {
        return hargaDasar + 20000;
    }

    @Override
    public void cetakInfoAntar() {
        System.out.println("Layanan Antar-Jemput Gratis LaundryKita");
    }

}