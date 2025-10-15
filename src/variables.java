public class variables {

    /*
    this document shows how we define variables
     */

    public static void main(String[] args) {

        int x = 2;   // int/str/float/double -> değişken tipini belirtir, x -> değişkenin adı, 2 -> değişkene atadığımız değer.
        int y;  // değişkenlere değer atamak zorunda değiliz.
        y = 10; // bunu önce bellekte y isimli bir kutucuk tanımladık ve daha sonra bu satırda y kutucuğunun içine değer atadık gibi hayal edebilrisiniz.
        System.out.println(y + x);

        float pi = (float) 3.14; // float ve double ondalıklı sayıları tutmak için kullanılır. Aralarındaki fark float daha az yer kaplar.
        //double pi = 3.14;
        System.out.println("this my float: "+pi);

        String name = "Veli"; //String veri tipi içinde metinleri tutabiliriz.
        System.out.println("My name is "+name); //Javada satır sonlarına ';' konulur.
    }

}
