import java.util.Scanner;

public class MULTI {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x ,i,s;
        do{
        System.out.println("donner un nbr entre 1a10:");
        x=sc.nextInt(); }
        while ((x>10)||(x<0));
        System.out.println("table de multiplicationde"+x);
        for (i=1;i<=10;i++){
            s=x*i;
            System.out.println(x+"*"+i+"="+s);}

    }

}
