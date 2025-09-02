package lec7_String;

import java.util.Scanner;

public class ex9_FormataNumberString 
{
    public static String formatNumber(String s) 
    {
        StringBuilder sb = new StringBuilder(s);
        int length = sb.length();

        for (int i = length - 3; i > 0; i -= 3) 
        {
            sb.insert(i, ",");
        }

        return sb.toString();
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number string: ");
        String s = sc.nextLine();

        String formatted = formatNumber(s);
        System.out.println("Formatted number: " + formatted);
    }
}
