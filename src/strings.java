public class strings {

    // in this tutorial you will lear string methods

    public static void main(String[] args) {

        String s = "this is my string";

        s = s.toUpperCase();    // toUpperCase() metodu stringin tüm karakterlerini büyük harfler yazar.

        int ilkbosluk = s.indexOf(" "); // indexOf metodunu kullanarak string içerisinde aradığımız bir değerin ilk indexine ulaşabiliriz. String içindeki ilk boşluk karakterinin dizinini döndürür. Index numarası integer olacağından bu degeri bir int değiskeni içinde tutuyoruz.

        String sub = s.substring(ilkbosluk); //substring metodu ile verdiğimiz index'ten sonraki karakterleri yazdırabiliriz. İndex olarak ilkbosluk değişkenini verdiğim için 'this' kelimesinden sonraki kelimeleri ekrana yazdırmalı.
        String sub2 = s.substring(0, ilkbosluk); //substring metoduna başlangıç ve bitiş indexi verebiliriz.



        System.out.println("String: " + s);
        System.out.println(("İlk bosluk: " + ilkbosluk));
        System.out.println(("Substring: " + sub));
        System.out.println(("Substring: " + sub2));

        System.out.println("9.karakter: " + s.charAt(9));   //charAt metodunu kullanarak stringimizin 9. indeksindeki karakteri ekrana yazdırıyoruz.
    }
}
