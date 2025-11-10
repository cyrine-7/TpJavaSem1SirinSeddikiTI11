import java.util.Scanner;

public class pair {
public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        do{System.out.println("donner n"); n=sc.nextInt();}
        while(n<0);
        if (n%2==0) {System.out.println("pair");}
        else{System.out.println("impair");}    
        
}
}