package Loops.ForLoops.whileloop;

import java.util.Scanner;

// keep asking until the specific value we got
public class keepAsking
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a no:");
        int num = sc.nextInt();
        while (num != 0)
        {
            System.out.print("enter a no:");

            num = sc.nextInt();

        }

        System.out.println("you got zero");

        sc.close();

    }
}
