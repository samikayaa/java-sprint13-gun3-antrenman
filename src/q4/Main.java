package q4;

//obj instance üzerinden special isimli metod çağrılmak istenmektedir.
// Bu işlemi gerçekleştirebilmek için obj instance’ı Child sınıfa cast edip
//      child isimli bir instance değerine atayınız.
// Daha sonra bu instance üzerinden special metodunu çalıştırınız.

public class Main {
    public static void main(String[] args) {
        Parent obj = new Child(); // obj aslında Child nesnesini gösteriyor

        // 1️⃣ obj'yi Child tipine cast et
        Child child = (Child) obj;

        // 2️⃣ child instance'ı üzerinden special() metodunu çağır
        child.special();
    }
}