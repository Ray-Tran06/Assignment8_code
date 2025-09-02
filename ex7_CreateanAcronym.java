package lec7_String;

import java.util.Scanner;

public class ex7_CreateanAcronym 
{
    public static String createAcronym(String phrase) 
    {
        String[] words = phrase.split(" ");
        StringBuilder acronym = new StringBuilder();

        for (String word : words) 
        {
            if (!word.isEmpty()) 
            {
                acronym.append(Character.toUpperCase(word.charAt(0)));
            }
        }

        return acronym.toString();
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a phrase: ");
        String s = sc.nextLine();

        String acronym = createAcronym(s);
        System.out.println("Acronym: " + acronym);
    }
}
