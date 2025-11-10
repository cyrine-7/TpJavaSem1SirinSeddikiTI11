import java.util.Scanner;

public class jour {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x,a;
        System.out.println("donner le numero de mois");
        x=sc.nextInt();
        System.out.println("donner l'année'");
        a=sc.nextInt();
        switch (x) {
            case 1:{System.out.println("janvier");}
                break;
            case 2:{System.out.println("fevrier");}
                
                break;
            case 3:{System.out.println("mars");}
                
                break;
            case 4:{System.out.println("avril");}
                
                break;
            case 5:{System.out.println("mai");}
                
                break;
            case 6:{System.out.println("juin");}
                
                break;
            case 7:{System.out.println("juillet");}
                
                break;
            case 8:{System.out.println("aout");}
                
                break; 
            case 9:{System.out.println("septembre");}
                
                break;
            case 11:{System.out.println("novembre");}
                
                break; 
            case 12:{System.out.println("decembre");}
                
                break;                           
            default:{System.out.println("impossible,ce mois n'existe pas");}
            if(x % 2 ==1) {System.out.println(x+"possede 31jour");}
            else if(x==2){
                if (a%400!=0) {System.out.println("en"+ a+"le mois n2a 29jours");}
                else{System.out.println("en"+ a+"le mois n2a 28jours");}}
            else {System.out.println("possede 30jour");}    
                    
                
            }
                
        }

    }


