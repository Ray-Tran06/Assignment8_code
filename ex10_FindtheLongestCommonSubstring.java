package lec7_String;

import java.util.Scanner;

public class ex10_FindtheLongestCommonSubstring 
{
    public static String findLongestCommonSubstring(String s1, String s2) 
    {
        String longer = s1.length() >= s2.length() ? s1 : s2;
        String shorter = s1.length() < s2.length() ? s1 : s2;

        String longest = "";

        for (int i = 0; i < shorter.length(); i++) 
        {
            for (int j = i + 1; j <= shorter.length(); j++) 
            {
                String s = shorter.substring(i, j);
                if (longer.contains(s) && s.length() > longest.length())
                {
                    longest = s;
                }
            }
        }

        return longest;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        String result = findLongestCommonSubstring(s1, s2);
        System.out.println("Longest common substring: " + result);
    }
}
