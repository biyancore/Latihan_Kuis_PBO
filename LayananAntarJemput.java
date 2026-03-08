package laundrykita;

public interface LayananAntarJemput { //fitur khusus class ini. cuman dimiliki class ini. method ini nanti dimasukin ke class tertentu. 
                                // di soal, ini hanya dimasukin ke class PaketExpress karna PaketReguler gapunya method antar-jemput
                                // konsepnya nanti di implement

    void cetakInfoAntar(); //interface hanya mendefinisikan methodnya saja, tanpa isi.
                           //artinya nanti class yang menggunakan interface ini wajib membuat isi methodnya.
                           // gapakai parameter karna cuman output teks, bukan butuh nilai/mengembalikan nilai

}

//note :
//di interface method hanya berupa deklarasi
//interface hanya menentukan bahwa method itu harus ada, tapi tidak menentukan isi methodnya.
//isi method harus dibuat di class yang mengimplementasikan interface