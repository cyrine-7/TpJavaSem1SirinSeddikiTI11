import java.util.Scanner;

public class EAU {
    public static void main(String[] args) {
        Scanner sc= new  Scanner (System.in);
        int x;
        System.out.println("donner la temperature de l'eau:");
        x=sc.nextInt();
        if (x<0) {System.out.println("glace");}
        else{ if ( x>0 & x<100) {System.out.println("eau");}
        else {System.out.println("vapeur");}

            
    }
            
        

    }


}
