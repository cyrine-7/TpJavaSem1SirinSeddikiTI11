import java.util.Scanner;

public class positif {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n,i,f=1;
         do{
        System.out.println("donner un entier positif:");
        n=sc.nextInt(); }
        while ((n<0));
        if (n==0) {System.out.println("0!"+"=1");}
        else{

         for(i=1;i <= n;i++){
            f=f*i;
           }
            System.out.println(n+"!="+f);
        }
        
    }
}
