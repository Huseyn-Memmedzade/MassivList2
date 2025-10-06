package arraylist;

import java.util.ArrayList;

public class MassivList2 {


    public static void main(String[] args) {


        ArrayList<String> qonaqlar = new ArrayList<>();
        qonaqlar.add("Anar");
        qonaqlar.add("Nərgiz");
        qonaqlar.add("Elvin");

        qonaqlar.remove("Anar");
        System.out.println(" Anar Gele Bilmeyecek");
        System.out.println(" Bu Qonaqlar Gelecek : " + qonaqlar);
    }


}
