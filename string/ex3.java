import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
String ch,ch1="";int i,n,v;
System.out.println("donner une chaine");
ch=sc.nextLine();

for(i=ch.length()-1;i>=0;i--){
    ch1=ch1+ch.charAt(i);
}
System.out.println(ch1);
for(n=0;n<ch.length()-1;n++){
    for(v=ch1.length()-1;v>=0;v--){
        if (ch.charAt(n)==ch1.charAt(v)) {
           System.out.println("c'estun palindrome"); 
        }
        else{System.out.println("c'est n'est pas un palindrome");}
    }

}




        
    }

}
