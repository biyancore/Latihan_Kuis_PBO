package laundrykita;

public abstract class PaketCuci {
    
    protected String namaPaket;
    protected double hargaDasar;

    public PaketCuci(String namaPaket, double hargaDasar) throws DataPaketTidakValidException { //class induk buat CuciReguler dan CuciExpress
        
        if (hargaDasar <= 0) {
            throw new DataPaketTidakValidException("Harga dasar tidak boleh 0 atau negatif");
        }

        this.namaPaket = namaPaket;
        this.hargaDasar = hargaDasar;
    }

    public abstract double hitungTotalBiaya(); // method ini gapunya isi. subclass harus bikin method hitungTotalBiaya sesuai versi paketnya masing masing

    public String getNamaPaket() {
        return namaPaket; //Method ini digunakan untuk mengambil nilai dari atribut namaPaket. Karena modifiernya protected.
                          // data (atribut) tidak diakses langsung dari luar class (encapsulation).
                          // getter digunakan untuk mengakses data dari luar class, terutama dari Main program.
    }
    
     public double gethargaDasar() {
        return hargaDasar;
    }



}   