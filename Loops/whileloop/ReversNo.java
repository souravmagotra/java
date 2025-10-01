package Loops.whileloop;
// revers the  number by using while loop
public class ReversNo
{
    public static void main(String[] args)
    {
        int i = 456;
        int rev = 0;
        while(i>0)
        {
            int m = i%10;
            rev = rev*10+m;
            i = i/10;

        }
        System.out.println(rev);
    }
}
