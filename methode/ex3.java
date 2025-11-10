import java.util.Scanner;

public class ex3 {
    Scanner sc =new Scanner(System .in);
    public static int lecturen(){
         Scanner sc =new Scanner(System .in);
        int x;
        do{
            System.out.println("donner un entier positif:");
            x=sc.nextInt();
        } 
        while(x<0);
        return x;
    }
    public static double calculesomme(int x){
        int i ;
        double s;
         s=0;
        for (i=1;i<=x;i++){
            s=s+Math.pow(i,2);

        }
        return s;
    }
    public static void main(String[] args) {
       int x;
       double s;
       x=lecturen();
       s=calculesomme(x);
       System.out.println("la somme de"+x+"premier carrèes est"+s);
    }
}
