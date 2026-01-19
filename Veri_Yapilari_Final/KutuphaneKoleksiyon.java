package Veri_Yapilari_Final;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;


     class Kitap {
        String isbn;
        String ad;

        public Kitap(String isbn, String ad) {
                 this.isbn = isbn;
                this.ad = ad;
    }


             @Override
            public boolean equals(Object esitMi) {

                 if (this == esitMi) {

                     return true;
                 }

                if (esitMi == null || getClass() != esitMi.getClass())

                    return false;

                Kitap kitap = (Kitap) esitMi;

                return Objects.equals(isbn, kitap.isbn);
            }

                @Override
                public int hashCode() {
                return Objects.hash(isbn);
             }
            }

            public class KutuphaneKoleksiyon {

            private HashSet<Kitap> kitapArsivi;

            private HashMap<Integer, String> uyeListesi;
            private HashMap<String, Integer> oduncListesi;

            private KutuphaneSira siraVeGecmisYonetimi;

                public KutuphaneKoleksiyon() {

                this.kitapArsivi = new HashSet<>();

                    this.uyeListesi = new HashMap<>();
                    this.oduncListesi = new HashMap<>();

                    this.siraVeGecmisYonetimi = new KutuphaneSira();
        }


             public void kitapEkle(String isbn, String ad) {
            Kitap yeniKitap = new Kitap(isbn, ad);


            if (kitapArsivi.add(yeniKitap)) {
            System.out.println("Kitap eklendi: " + ad);

            siraVeGecmisYonetimi.islemKaydet("Eklendi: " + ad);
             }

            else {
            System.out.println("HATA: Bu ISBN (" + isbn + ") zaten sistemde var!");
         }
        }


        public void uyeKaydet(int uyeId, String uyeAdi) {

        if (!uyeListesi.containsKey(uyeId)) {
            uyeListesi.put(uyeId, uyeAdi);

        }
    }


    public void kitapOduncVer(String isbn, int uyeId) {

        Kitap kontrolIcin = new Kitap(isbn, "");

        if (!kitapArsivi.contains(kontrolIcin)) {
            return;
        }


        if (!uyeListesi.containsKey(uyeId)) {
            return;
        }

        if (oduncListesi.containsKey(isbn)) {
            return;
        }


        oduncListesi.put(isbn, uyeId);

        String alanKisi = uyeListesi.get(uyeId);
        siraVeGecmisYonetimi.islemKaydet("Ödünç Verildi: ISBN " + isbn);
    }
}