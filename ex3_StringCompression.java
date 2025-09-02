
package lec7_String;

import java.util.Scanner;

public class ex3_StringCompression 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) 
            {
                count++;
            } 
            else 
            {
                compressed.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        System.out.println(compressed.toString());

    }
}
