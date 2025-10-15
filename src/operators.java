public class operators {
    //operators
    public static void main(String[] args) {

        int a=10, b=20, c=30;   //Degiskenleri bu sekilde art arda tanımlayabiliriz.

        System.out.println("Sonuc: " + (a + b + c));    // a+b+c değerlerini toplayıp ekrana yazdırıyoruz.
        System.out.println("Sonuc: " + a + b + c);  //islemi parantez icine almazsak degiskenleri tek tek string icine ekleyecek.
        System.out.println("Sonuc: " + (a - b - c));

        System.out.println("Sonuc: " + a*b);    //islem onceligine göre carpma islemi once yapılacagından a*b islemini parantez icine almamıza gerek yok.
        System.out.println("Sonuc: " + c/a);

        System.out.println("Sonuc: " + a/b);    //sonucu 0 dondurur cunku bu bir int deger. Eger float olsaydı 0.5 sonucunu görecektik.
        System.out.println("Sonuc: " + (float)((float)a/(float)b)); //type casting

        System.out.println("Sonuc: " + (10 >> 2));  // 1010 -> 0101 -> 0010 = 2.    10 sayısını ikilik tabanda 2 adım sağa kaydırır.
        System.out.println("Sonuc: " + (10 << 2));
        System.out.println("Sonuc: " + (10 >>> 2)); //Sondaki değeri başa atarak kaydırma işlemini yapar.

        System.out.println("Sonuc: " + (10 > 2));   //Boolean sonuc dondurur (true, false). 10, 2'den buyuk mu?
        System.out.println("Sonuc: " + (10 < 2));
    }
}