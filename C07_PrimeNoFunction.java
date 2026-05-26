import java.util.Scanner;

public class C07_PrimeNoFunction {

    public static int prime(int n)
    {
        if(n<0)
            return -1;
        else if(n==1)
        {
            System.out.println("1 is neither prime nor composite");
            return 0;
        }
        else if(n==2)
            return 1;
        else
        {
            for(int i=2;i<n;i++)
            {

                if(n%i==0)
                    return 0;
            }
        }
        return 1;
    }
    

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int num=sc.nextInt();
        int result=prime(num);
        if(result==1)
            System.out.println(num+" is a prime number");
        else if(result==0)
            System.out.println(num+" is not a prime number");
        else
            System.out.println("Invalid input");
    }
}
