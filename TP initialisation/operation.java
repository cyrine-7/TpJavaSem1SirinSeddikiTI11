public class operation {
public static void main(String[] args) {
    int a=8,b=17;
    Boolean Res;
    Res=a>b;
    System .out.println("a>b?"+Res);
    Res=!(a>b);
    System.out.println("!(a>b)"+Res);
    Res=a==b;
    System.out.println("a==b"+Res);
    Res=a!=b;
    System.out.println("a!=b"+Res);
    Res=(a<b)&(a==b);
    System.out.println("(a<b)&(a==b)?:"+Res);
    Res=(a<b)|(a==b);
    System.out.println("(a<b)|(a==b)?:"+Res);
    Res= (a<b)^(a==b);
    System.out.println("(a<b)^(a==b)?"+Res);
    Res =a<b? true:false;
    System.out.println("a<b? true:false?"+Res);
    int x=4,y=10;
    /*x=y++;
    *System.out.println(x);
    *System.out.println(y);*/
    x=++y;
    System.out.println(x);
    System.out.println(y);
}
}