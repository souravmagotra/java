package Loops.ForLoops.whileloop;
// Program to find the sum of digits of a number
public class fsum
{
    public static void main(String[] args)
    {
        int n = 123;
        int  r = 0;
        while(n>0)
        {
            int l = n %10;
            r = r + l;
            n =  n /10;
        
        }
        System.out.println(r);
    }
}
