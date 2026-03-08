package laundrykita;

public class CuciReguler extends PaketCuci { //CuciRegular adalah turunan dari PaketCuci

    public CuciReguler(double hargaDasar) throws DataPaketTidakValidException {
        super("Cuci Regular", hargaDasar);
    }

    @Override
    public double hitungTotalBiaya() {
        return hargaDasar; //ngembaliin hargaDasar. karna total harga CuciReguler adalah hargaDasar
    }

}

//note :
// CuciReguler mewarisi : namaPaket, hargaDasar, method getNamaPaket()