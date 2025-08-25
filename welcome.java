public class welcome
{
public static void main(String[] args)
{
    String greeting = "welcome to core java!";
    System.out.println(greeting);
    for(int i = 0;i<greeting.length();i++){
        System.out.println("=");
        if(i == greeting.length() -1 ){
            System.out.println(i+1 + " total dari looping");
        }
    }
    System.out.println("berhasil");
}
}