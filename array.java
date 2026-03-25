import java.util.Scanner;
public class array {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        int n ;
        System.out.println("enter number of elements in an array");
        n=s.nextInt();

         int [] number= new int[n];


        
        for (int i=0;i<n;i++)

        {    
            System.out.print("enter "+(i+1)+" elements :");
        number[i]=s.nextInt();
    }

    System.out.println("numbers in array :");
        for (int i=0;i<n;i++)

        {    
             System.out.println(number[i]+"\t");
    }

           
         
    }

    
}
