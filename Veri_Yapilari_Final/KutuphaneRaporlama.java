package Veri_Yapilari_Final;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;


class KitapAnaliz {

    String ad;
    String kategori;
    int oduncSayisi;

    public KitapAnaliz(String ad, String kategori, int oduncSayisi) {
        this.ad = ad;
        this.kategori = kategori;
        this.oduncSayisi = oduncSayisi;
    }

    public String getAd() {
        return ad; }

    public String getKategori() {
        return kategori; }

    public int getOduncSayisi() {
        return oduncSayisi; }

    @Override
    public String toString() {
        return ad + " (" + kategori + ") - " + oduncSayisi + " kez";
    }
}


class OduncKayit {

    String kitapAdi;
    int uyeId;
    LocalDate islemTarihi;

    public OduncKayit(String kitapAdi, int uyeId, LocalDate islemTarihi) {
        this.kitapAdi = kitapAdi;
        this.uyeId = uyeId;
        this.islemTarihi = islemTarihi;
    }

    public LocalDate getIslemTarihi() { return islemTarihi; }
    public int getUyeId() {
        return uyeId; }

    @Override
    public String toString() {
        return "Kitap: " + kitapAdi + " | ÜyeID: " + uyeId + " | Tarih: " + islemTarihi;
    }
}

public class KutuphaneRaporlama {

    private List<KitapAnaliz> kitapListesi;
    private List<OduncKayit> islemListesi;

    public KutuphaneRaporlama() {

        this.kitapListesi = new ArrayList<>();
        this.islemListesi = new ArrayList<>();
        veriDoldur();
    }


    public void son30GunRaporu() {

        System.out.println("--- SON 30 GÜN RAPORU ---");

        LocalDate bugun = LocalDate.now();
        LocalDate otuzGunOnce = bugun.minusDays(30);

        List<OduncKayit> sonKayitlar = islemListesi.stream()

                .filter(kayit -> kayit.getIslemTarihi().isAfter(otuzGunOnce))
                .collect(Collectors.toList());

        sonKayitlar.forEach(System.out::println);
    }


    public void enPopuler5Kitap() {
        System.out.println("\n--- EN ÇOK OKUNAN 5 KİTAP ---");

        List<KitapAnaliz> top5 = kitapListesi.stream()

                .sorted((k1, k2) -> k2.getOduncSayisi() - k1.getOduncSayisi())

                .limit(5)
                .collect(Collectors.toList());

        top5.forEach(System.out::println);
    }


    public void uyeIstatistikleri() {
        System.out.println("\n--- ÜYE İŞLEM SAYILARI ---");


        Map<Integer, Long> uyeSayilari = islemListesi.stream()

                .collect(Collectors.groupingBy(OduncKayit::getUyeId, Collectors.counting()));

        uyeSayilari.forEach((id, sayi) ->
                System.out.println("Üye ID: " + id + " -> Toplam " + sayi + " işlem"));
    }


    public void kategoriGruplama() {
        System.out.println("\n--- KATEGORİYE GÖRE KİTAPLAR ---");


        Map<String, List<KitapAnaliz>> kategoriHaritasi = kitapListesi.stream()
                .collect(Collectors.groupingBy(KitapAnaliz::getKategori));

        kategoriHaritasi.forEach((kategori, kitaplar) -> {
            System.out.println("KATEGORİ: " + kategori);

            kitaplar.forEach(k -> System.out.println("  - " + k.getAd()));
        });
    }


    private void veriDoldur() {

        kitapListesi.add(new KitapAnaliz("Sefiller", "Roman", 50));
        kitapListesi.add(new KitapAnaliz("Nutuk", "Tarih", 80));
        kitapListesi.add(new KitapAnaliz("Kozmos", "Bilim", 45));
        kitapListesi.add(new KitapAnaliz("Suç ve Ceza", "Roman", 60));


        islemListesi.add(new OduncKayit("Sefiller", 101, LocalDate.now().minusDays(5)));
        islemListesi.add(new OduncKayit("Nutuk", 102, LocalDate.now().minusDays(10)));
        islemListesi.add(new OduncKayit("Kozmos", 101, LocalDate.now().minusDays(45)));

    }

}