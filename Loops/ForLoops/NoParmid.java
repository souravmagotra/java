package Loops.ForLoops;

public class NoParmid
{
    // print patterns of number and star  by using for loop and Methods()
    public static void main(String[] args)
    {
        Pattern1( 5);
        Pattern2(5);
        Pattern3(5);
        Pattern0(5);
        Pattern4(5);
        Pattern5(5);
        Pattern6(5);
        Pattern7(5);
        Pattern8(5);
        Pattern9(5);
        Pattern10(5);
        Pattern11(5);
// *
// **
// ***
// ****
// *****
//     *
//    **
//   ***
//  ****
// *****
//     *
//    * *
//   * * *
//  * * * *
// * * * * *
// * * * * *
//  * * * *
//   * * *
//    * *
//     *
// *****
// ****
// ***
// **
// *
// *****
//  ****
//   ***
//    **
//     *
// 1
// 12
// 123
// 1234
// 12345
//     1
//    12
//   123
//  1234
// 12345
// 12345
// 1234
// 123
// 12
// 1
// 12345
//  1234
//   123
//    12
//     1
// 1 2 3 4 5 
//  1 2 3 4
//   1 2 3
//    1 2
//     1
//     1
//    1 2
//   1 2 3
//  1 2 3 4
// 1 2 3 4 5
    }
    static void Pattern1( int n)
    {
        for(int row = 1 ; row <= n; row++)
        {
            for( int colm = 1; colm <= row; colm++)
            {
                System.out.print("*");
            }
            
            System.out.println();
        }
    }
    static void Pattern2( int m)
    {
        for(int  i = 1 ; i<=m;i++)
        {
            for( int j = 1;j<=m-i;j++){
                System.out.print(" ");
            }
            for( int k = 1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
            
        }
        
    }
    static void Pattern3( int o)
    {
        for(int  i = 1 ; i<=o;i++)
        {
            for( int j = 1;j<=o-i;j++){
                System.out.print(" ");
            }
            for( int k = 1;k<=i;k++){
                System.out.print("* ");
            }
            System.out.println();
            
        }
        
    }
        static void Pattern4( int p)
        {
            for(int row = 1 ; row <= p; row++)
            {
                for( int star = 1; star<= p-row+1; star++)
                {
                    System.out.print("*");
                }

                System.out.println();
            }
        }
        static void Pattern5( int q)
        {
            for(int row = 1 ; row <= q; row++)
            {
                for (int i = 1; i < row; i++)
                    {
                        System.out.print(" ");
                    }
                for( int star = 1; star<= q-row+1; star++)
                {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
        static void Pattern0( int b)
        {
            for(int row = 1 ; row <= b; row++)
            {
                for (int i = 1; i < row; i++)
                    {
                        System.out.print(" ");
                    }
                for( int star = 1; star<= b-row+1; star++)
                {
                    System.out.print("* ");
                }
                System.out.println();
            }
        }
            //print the number pattern
        static void Pattern6( int r)
        {
            for(int row = 1 ; row <= r; row++)
            {
                
                for( int colm = 1; colm<= row; colm++)
                {
                    System.out.print(colm);
                }
                System.out.println();
            }
        }
        
        static void Pattern7( int s)
        {
            for(int row = 1 ; row <= s; row++)
            {
                for(int space = 1;space <=s-row;space++)
                {
                System.out.print(" ");
                }
                
                for( int colm = 1; colm<= row; colm++)
                {
                    System.out.print(colm );
                }
                System.out.println();
            }
        }
        static void Pattern8( int g)
        {
            for(int row = 1 ; row <= g; row++)
            {
                // for(int space = 1;space <=g-row;space++)
                // System.out.print(" ");
                
                for( int colm = 1; colm<= g - row +1; colm++)
                {
                    System.out.print(colm);
                }
                System.out.println();
            }
        }
        public static void Pattern9( int x)
        {
            for( int row = 1; row <=x; row++)
            {
                for(int space = 1; space<row ;space++)
                {
                    System.out.print(" ");
                }
                for(int colm = 1; colm<=x-row+1;colm++)
                {
                    System.out.print(colm);
                }
                System.out.println();
            }
        }
        public static void Pattern10( int y)
        {
            for( int row = 1; row <=y; row++)
            {
                for(int space = 1; space<row ;space++)
                {
                    System.out.print(" ");
                }
                for(int colm = 1; colm<=y-row+1;colm++)
                {
                    System.out.print(colm+" ");
                }
                System.out.println();
            }
        }
        static void Pattern11( int z)
        {
            for(int row = 1 ; row <= z; row++)
            {
                for(int space = 1;space <=z-row;space++)
                {
                System.out.print(" ");
                }
                
                for( int colm = 1; colm<= row; colm++)
                {
                    System.out.print(colm +" " );
                }
                System.out.println();
            }
        }
        

}
