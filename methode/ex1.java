import java.util.Scanner;

public class ex1 {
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
    public static boolean estpaire(int c){
        boolean test;
        if (c%2==0) {test = true;}
        else{test = false;}
        return test;
    } 
    public static void main(String[] args) {
        
        int x,i ;
        for(i=0;i<=10;i++){ 
         x=lecturen(); 
         if (estpaire(x)== true) {System.out.println(x+"est paire");}
         else{System.out.println(x+"est impaire");}   
           
        }

        
    }
    
}
