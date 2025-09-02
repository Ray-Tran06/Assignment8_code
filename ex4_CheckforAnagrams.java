
package lec7_String;

import java.util.Scanner;
import java.util.Arrays;


public class ex4_CheckforAnagrams
{
    public static boolean isAnagram(String s1, String s2) 
    {
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        if (s1.length() != s2.length()) 
        {
            return false;
        }

        char[] a1 = s1.toCharArray();
        char[] a2 = s2.toCharArray();

        Arrays.sort(a1);
        Arrays.sort(a2);

        return Arrays.equals(a1, a2);
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        if (isAnagram(s1, s2)) 
        {
            System.out.println("The two strings are Anagrams.");
        } 
        else
        {
            System.out.println("The two strings are not Anagrams.");
        }
    }
}
