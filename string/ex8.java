import java.util.Scanner;
import java.util.StringTokenizer;

public class ex8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String ch;int i;
        System.out.println("donner une chaine");
        ch=sc.nextLine();
        StringTokenizer st1=new StringTokenizer(ch);
        while (st1.hasMoreTokens()) {
                System.out.println(st1.nextToken());
        }
        System.out.println(ch);

    }
}
