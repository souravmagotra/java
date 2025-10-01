package Loops.ForLoops.whileloop.doWhileLoop;
import java.util.Scanner;

// print a specific value  but also store some of other unspecific values!

public class specValue
{
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        int r = 0;
        int num;
        do
        {
            System.out.print("enter a no:");
            num = s.nextInt();
            if(num!=-1)
            {
                r += num;
            }
        }
        while(num!=-1);
        System.out.println("total no:" +r);
        s.close();
    }
}
