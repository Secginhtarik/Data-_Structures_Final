package Veri_Yapilari_Final;

public class KitapIslemler {

    NODE head;

        public KitapIslemler() {
            head = null;
        }

            public void KitapEkle(String KitapAdi){

                NODE EklencekKitap = new NODE(KitapAdi);

                    if(head == null){
                        head = EklencekKitap;
                    }

                    else{
                        NODE temp = head;

                            while(temp.getNext() != EklencekKitap){

                            temp = temp.getNext();
                            }

                            temp.setNext(EklencekKitap);
                }
        }

            public void Listeleme() {

                    if(head == null){

                            return;
                        }

                        NODE temp = head;



                   while (temp != null) {

                    System.out.print(temp.getKitapAdi() + " -> ");

                    temp = temp.getNext();
                    }
        }


        public void Silme(String silinecekKitap) {

                     if (head == null) {

                         return;
                     }

                     if (head.getKitapAdi().equals(silinecekKitap)) {

                      head = head.getNext();

                        return;
                        }

                        NODE temp = head;
                        NODE onceki = null;


                    while (temp != null && !temp.getKitapAdi().equals(silinecekKitap)) {
                        onceki = temp;
                        temp = temp.getNext();
                        }

                     if (temp != null) {
                    onceki.setNext(temp.getNext());


                    }

                    else {

                     }
        }

}











