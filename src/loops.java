public class loops {

    //Döngüler

    public static void main(String[] args) {

        //for döngüsü
        for(int i = 0; i<10; i++) { // loop variable. "int i = 0; i<10; i++" integer bir i değişkeni oluşturduk ve onu sıfıra eşitledik sonra bir koşul tanımladık i<10 olana kadar bu döngü çalışacak son olarak "i++" ile döngünün her adımında i'yi bir arttırmasını istedik.
            System.out.println("for: " + i);
        }


        //while döngüsü
        //for döngüsü ile yaptığımız döngünün aynısını while ile tasarlayalım.
        int i = 0;
        while (i <10) {
            System.out.println("while: "+ i);
            i++;
        }


        //do_while döngüsü
        i = 0;
        do {
            System.out.println("do_while: "+ i);
            i++;
        } while(i<10);  //önce do kullanarak döngünün ne yapacağını tanımlıyoruz sonra while ile şartı belirtiyoruz.


    }
}