public class C03_IfElse {
    public static void main(String args[])
    {
        int a=10;
        int b=20;
        int c=30;

        if(a>b)
            System.out.println("a is greater than b");
        else
            System.out.println("b is greater than a");

        //if else-if else
            if(a>b && a>c)
                System.out.println("a is greatest");
            else if(b>a && b>c)
                System.out.println("b is greatest");
            else
                System.out.println("c is greatest");

            //Ternary operator

            String d=a%2==0?"Even":"Odd";
            System.out.println("a is "+d);
        

    }
    
}
