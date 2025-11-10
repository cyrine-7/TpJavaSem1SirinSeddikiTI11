import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String ch ;
       do{
        System.out.println("donner un verbe de premier degre:");
        ch=sc.nextLine();
       }while(ch.length()-1=='r'&ch.length()-2=='e');
       if (ch=="aller") {
        System.out.println("ce n'est pas un verbe de premier groupe");
       do{
        System.out.println("donner un verbe de deuxieme  degre:");
        ch=sc.nextLine();
       }while(ch.length()-1=='r'&ch.length()-2=='i');
       if (ch=="fenir") {
        System.out.println("ce n'est pas un verbe de deuxieme  groupe");
        
       } }
    
    }
}
