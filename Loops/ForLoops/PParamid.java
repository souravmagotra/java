package Loops.ForLoops;
// pattern for proper trianguler paramid
public class PParamid
{
        public static void main(String[] args)
        {
        int n = 5;
        
        for(int i = 1;i<=n;i++)
        {
            for(int k = 1; k<=n-i;k++)
            {
                System.out.print(" ");
            }
            for(int j = 1;j<=i;j++)
            {
            System.out.print("* ");
            }
            System.out.println();// it will help to go in next line
        }
    }
}

