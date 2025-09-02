package lec7_String;

import java.util.Scanner;

public class ex8_CountWordsinaString 
{
    public static int countWords(String s) 
    {
        s = s.trim();
        if (s.isEmpty()) {
            return 0;
        }
        String[] words = s.split("\\s+");
        return words.length;
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int wordCount = countWords(str);
        System.out.println("The number of words in the string is: " + wordCount);

    }
}
