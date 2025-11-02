import java.util.Arrays;
import java.util.LinkedList;


public class App {
    public static void main(String[] args) throws Exception {
//no. 1 Buatlah sebuah deklarasi variabel dengan tipe data integer yang bernama ‘StrukturBaris’?
         int StrukturBaris = 10;
         System.out.println("Nilai dari StrukturBaris adalah: " + StrukturBaris);

//no. 2 Buatlah sebuah deklarasi variabel dengan tipe data string yang bernama ‘KataBaru’ yang berisi kata ‘Deklarasi tipe data String’?
         String KataBaru = "Deklarasi tipe data String";
         System.out.println("Isi dari KataBaru adalah: " + KataBaru);    

//no. 3 Buatlah pendeklarasian array satu dimensi dengan nama ‘empatAngka’, tipe data integer, yang berisi angka (07, 10, 20, 23)? Pendeklarasian tersebut dengan menggunakan bahasa pemrograman Java.
         int [] empatAngka = {07, 10, 20, 23};
         System.out.print("arraySatu = ");
         for (int chandra : empatAngka) System.out.print(chandra + " ");

//no. 4 Buatlah pendeklarasian array dua dimensi dengan nama ‘Angka’, tipe data String, yang terdiri dari tiga baris dan tiga kolom, isi baris dan kolom berisi angka berikut (1, 3, 5, 14, 19, 20, 22, 27, 29) Pendeklarasian tersebut dengan menggunakan bahasa pemrograman Java. 
         String [][] arrayDua = {
         {"1", "3", "5"}, 
         {"14", "19", "20"},
         {"22", "27", "29"}   
         };
         System.out.println("\n" + "arrayDua");
         for(String[] chandra : arrayDua) {
         System.out.println(Arrays.toString(chandra));
         }
          
//no. 5 Buatlah deklarasi linked list dengan nama 'listAngka' yang memiliki list (22, 19, 44, 60, 72), Pendeklarasian tersebut dengan menggunakan bahasa pemrograman Java.
         LinkedList <Integer> listAngka = new LinkedList<Integer>();
         listAngka.add(22); 
         listAngka.add(19); 
         listAngka.add(44); 
         listAngka.add(60);
         listAngka.add(72);
         System.out.println("listAngka = " + listAngka);

    }
}
