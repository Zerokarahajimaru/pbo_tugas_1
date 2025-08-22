public class Soall {
    public static void main(String[] args){
        byte angka1= 125;
        byte angka2 =6;
        byte hasil= (byte) (angka1 + angka2);

        System.out.println("hasil 1 " + hasil);
        //output -125 dikarenakan byte hanya menampung -128 sampai 127 dan butuh casting byte 
        //agar saat mentok 127 dia menjadi negatif
    }
}