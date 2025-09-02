package lec7_String;

import java.util.Scanner;

public class ex2_Capitalize_a_ProperName 
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        String[] words = name.trim().split("\\s+");
        StringBuilder s = new StringBuilder();

        for (String w : words) {
            String formatted = w.substring(0, 1).toUpperCase() + w.substring(1).toLowerCase();
            s.append(formatted).append(" ");
        }

        System.out.println(s.toString().trim());
    }
}
