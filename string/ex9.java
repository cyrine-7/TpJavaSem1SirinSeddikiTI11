import java.util.Scanner;
import java.util.StringTokenizer;

public class ex9 {
       public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String ch,ch2,ch3,ch4,ch5,ch6,ch7;
        System.out.println("donner cotre nom");
        ch=sc.nextLine();
        System.out.println("donner cotre prenomnom");
        ch2=sc.nextLine();
        System.out.println("donner cotre numero");
        ch3=sc.nextLine();
        System.out.println("donner cotre datte de naissance");
        ch4=sc.nextLine();
        System.out.println("donner cotre ville");
        ch5=sc.nextLine();
        System.out.println("donner cotre specialite de bac");
        ch6=sc.nextLine();
        System.out.println("donner la datte que vous prend votre bac");
        ch7=sc.nextLine();
        StringTokenizer st1=new StringTokenizer(ch);
        while (st1.hasMoreTokens()) {
                System.out.println(st1.nextToken());
        }
        System.out.println(ch);

}
}