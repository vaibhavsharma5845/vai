import java.util.*;
public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("first digit = ");
        int x = sc.nextInt();
        System.out.println("secound digit");
        int y = sc.nextInt();
        System.out.println("enter 1 for + \n enter 2 for - \n enter 3 for * \n enter 4 for / \n enter 5 for % \n only enter number shown above otherwise calculator not work . ");
        int button = sc.nextInt();
        
        switch(button) {
            case 1: System.out.println(x+y);
            break;
            case 2:System.out.println(x-y);
            break;
            case 3: System.out.println(x*y);
            break;
            case 4: 
            if(y==0) {
                System.out.println("invalid");
            } else {
                System.out.println(x/y);
            }
            break;

            case 5 : 
            if (y==0) {
                System.out.println("invalid");
            } else {
                System.out.println(x%y);
            }
            break;
            default :
            System.out.println("invalid");

            


        
        }

    }
    
}
