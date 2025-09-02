
package lec7_String;

import java.util.Scanner;

public class ex1_ReversetheWordsinaSentence 
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String n = sc.nextLine();

        String[] s = n.split(" ");

        StringBuilder r = new StringBuilder();

        for (int i = s.length - 1; i >= 0; i--) 
        {
            r.append(s[i]);
            if (i != 0) 
            {
                r.append(" ");
            }
        }
        System.out.println("Reversed sentence: " + r.toString());
    }
}
