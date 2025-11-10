import java.util.Scanner;

public class ex4 {
    Scanner sc =new Scanner(System .in);
    public static int lecturen (){
         Scanner sc =new Scanner(System .in);
        int x;
        do{
            System.out.println("donner un entier positif:");
            x=sc.nextInt();
        } 
        while(x<0);
        return x ;
    }
    public static boolean armstrong(int x){
        int i;
        String n1=String.valueOf(x);
        for (i=0;i<=n1.length()-1)

    }
}
