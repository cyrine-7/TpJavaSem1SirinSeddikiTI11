import java.util.Scanner;

public class ex5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ch;int i,j=0;
        do{
            System.out.println("donner une phrase:");
            ch= sc .nextLine();
    
        }while(ch.length()>50);
        for (i=0;i<ch.length();i ++){
            if ( ch.charAt(i)>='a' & ch.charAt(i)<='z') {j=j+1;
        }}
        System.out.println("il y 'a "+j+" lettre miniscule");
}
}