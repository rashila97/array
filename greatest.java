import java.util.Scanner;

public class greatest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int x,y,z;
        System.out.println("enter any number");
        x=s.nextInt();
         System.out.println("enter any number");
        y=s.nextInt();
         System.out.println("enter any number");
        z=s.nextInt();
        if(x>y && x>z){
            System.out.println("x is greatest");
        }
        else if(y>z && y>x){
            System.out.println("y is greatest");
        }
        else{
            System.out.println("z is greatest");
        }

    }

    
}
