import java.util.Scanner;

public class ligne {
public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x,i;
     
        do{ System.out.println("donner le nbr de ligne:");
        x=sc.nextInt(); }
        while ((x<0)); 
        for(i=1;i >= x;i++){
            

            System.out.println("*");
            
        }
        

}
}