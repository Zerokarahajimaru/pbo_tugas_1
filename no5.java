import java.util.Scanner;

class acuy2{
    public static void main(String [] argsv){
        Scanner input= new Scanner(System.in);
        
        String a = input.nextLine();
        String b = input.nextLine();
        System.out.println("total char "+ (a.length() + b.length() ));
        if(a.charAt(0)  > b.charAt(0)){
            System.out.println("yes");
        }else
            System.out.println("NO");
        a=a.substring(0, 1).toUpperCase() + a.substring(1);
        b=b.substring(0, 1).toUpperCase() + b.substring(1);
        
        System.out.println(a +" "+ b);
        input.close();
    }
}