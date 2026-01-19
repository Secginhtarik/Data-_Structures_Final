package Veri_Yapilari_Final;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class KutuphaneSira {

    private Stack<String> islemGecmisi;
    private Queue<String> beklemeSirasi;

    public KutuphaneSira() {
        this.islemGecmisi = new Stack<>();
        this.beklemeSirasi = new LinkedList<>();
    }

    public void islemKaydet(String yapilanIslem) {
        islemGecmisi.push(yapilanIslem);

        if (islemGecmisi.size() > 10) {
            islemGecmisi.remove(0);
        }
    }

    public void geriAl() {
        if (islemGecmisi.isEmpty()) {
            return;
        }
        String sonIslem = islemGecmisi.pop();

    }

    public void gecmisiGoster() {

        for (int i = islemGecmisi.size() - 1; i >= 0; i--) {
            System.out.println(islemGecmisi.get(i));
        }
    }

    public void sirayaUyeEkle(String uyeAdi) {
        beklemeSirasi.offer(uyeAdi);

    }

    public void siradakiUyeyeVer() {
        if (beklemeSirasi.isEmpty()) {
            return;
        }
        String siradakiKisi = beklemeSirasi.poll();
    }
}


