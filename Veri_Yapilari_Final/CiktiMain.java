package Veri_Yapilari_Final;

public class CiktiMain {

    public static void main(String[] args) {

        KutuphaneKoleksiyon yonetici = new KutuphaneKoleksiyon();

        KutuphaneRaporlama raporlayici = new KutuphaneRaporlama();

        yonetici.kitapEkle("978-1", "Sefiller");
        yonetici.kitapEkle("978-2", "Nutuk");
        yonetici.kitapEkle("978-3", "Suç ve Ceza");
        yonetici.kitapEkle("978-4", "Harry Potter");

        yonetici.uyeKaydet(101, "Ali Yılmaz");
        yonetici.uyeKaydet(102, "Ayşe Demir");
        yonetici.uyeKaydet(103, "Mehmet Öz");


        yonetici.kitapOduncVer("978-1", 101);
        yonetici.kitapOduncVer("978-4", 102);

        yonetici.kitapEkle("978-99", "Hatalı Kitap");

        raporlayici.kategoriGruplama();

    }
}