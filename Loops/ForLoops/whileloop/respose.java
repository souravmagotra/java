package Loops.ForLoops.whileloop;

import java.util.Scanner;
// keep asking the condition I set ;
public class respose
{
    public static void main(String[] args) 
    {
        Scanner sc = new  Scanner(System.in);

        String response = "";

        while(!response.equals("end"))
        {
            System.out.println("you are playing game:");
            System.out.print("press end to quit the game:");
            response = sc. nextLine(). toLowerCase();
        }
        System.out.println("you quit the game");
        sc.close();
    }
}
