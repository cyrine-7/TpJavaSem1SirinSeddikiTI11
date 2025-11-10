import java.util.Scanner;

public class ex6 {
    public static int fact (int n){
        int d,i;
        d=1;
        for (i=0;i<=n;i--){
            d=d*i;

        }
    }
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
    public static void main(String[] args) {
        int n,f;
        n=lecturen();
        f=fact(n);
        System.out.println("le factorielle de "+n+"est"+f);
    }
}
