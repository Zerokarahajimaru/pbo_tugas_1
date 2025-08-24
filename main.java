import java.math.BigInteger;
import java.util.Scanner;

class acuy{
    public static void main(String [] argsv){
        System.out.println("masukan no untuk diperiksa type data");
        Scanner input = new Scanner(System.in);
        BigInteger number_to_convert = input.nextBigInteger();
        if(number_to_convert.compareTo    (BigInteger.valueOf   (utils.convert_positif   (64) * -1)) >= 0 && number_to_convert.compareTo    (BigInteger.valueOf   (utils.convert_positif   (64) -1  ))<= 0 ){
            System.out.println(number_to_convert + " can be fitted in:");
            System.out.println("* long");
            
            if(number_to_convert.compareTo    (BigInteger.valueOf   (utils.convert_positif   (32) * -1)) >= 0 && number_to_convert.compareTo    (BigInteger.valueOf   (utils.convert_positif   (32) -1  ))<= 0 ){
                 System.out.println("* int");
            }
            if(number_to_convert.compareTo    (BigInteger.valueOf   (utils.convert_positif   (16) * -1)) >= 0 && number_to_convert.compareTo    (BigInteger.valueOf   (utils.convert_positif   (16) -1  ))<= 0 ){
                System.out.println("* short");
            }
            if(number_to_convert.compareTo    (BigInteger.valueOf   (utils.convert_positif   (8) * -1)) >= 0 && number_to_convert.compareTo    (BigInteger.valueOf   (utils.convert_positif   (8) -1  ))<= 0 ){
                System.out.println("* byte");
            }
       
    }else 
        System.out.println(number_to_convert + " cant be fitted anywhere");
        input.close();
    }
}
/*
return -1 kalau lebih kecil
return 0 kalau sama
return 1 kalau lebih besar
 */
class utils{
    static long convert_positif(long bit){
        BigInteger count =new BigInteger( "1");
        if(bit > 0){
            for(int i = 1 ;i < bit ; i++ ){
                count = count.add(count); 
            }
            return count.longValue();
        }else{
            return 0;
        }
    }
}   
