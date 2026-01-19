package Veri_Yapilari_Final;

public class NODE {

    private String KitapAdi;
    private NODE next;

    public NODE(String kitapAdi) {

        this.KitapAdi = kitapAdi;
        this.next = null;
    }

    public String getKitapAdi() {
        return KitapAdi;
    }

    public void setKitapAdi(String kitapAdi) {
        KitapAdi = kitapAdi;
    }

    public NODE getNext() {
        return next;
    }

    public void setNext(NODE next) {
        this.next = next;
    }

}






















