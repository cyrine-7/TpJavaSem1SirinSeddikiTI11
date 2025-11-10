import java.util.Scanner;

public class ex2 {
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
    public static int compter(int c){
        int n; 
        String n1=String.valueOf(c);
        n = n1.length();
        return n;

    }
    public static void main(String[] args) {
        int d,x;
        d=lecturen();
        x=compter(d);
        System.out.println(x+"est la nbre de chiffre de "+d);
    }
}
