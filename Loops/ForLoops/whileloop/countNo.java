package Loops.ForLoops.whileloop;


import java.util.Scanner;
public class countNo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print(" enter the no:");
        int num = sc.nextInt();
        int count =0;
        while( num > 0)
        {
            System.out.println(" count:" +count);
            num = num/10;
            count++;
        }
        System.out.println("the count is="+count);
        sc.close();


        
    }
}
