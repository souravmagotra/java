package Loops.ForLoops.whileloop.doWhileLoop;

import java.util.Scanner;
// asking password from user  by using Scanner class
// also with do while loop

public class passAsk
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        String response = "";
        do
        {
            System.out.print("enter the password:");
            response = sc.nextLine();
        }
        while(!response.equals("java 123"));

        System.err.println("password matched");

        sc.close();

    }
}
