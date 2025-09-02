package lec7_String;

import java.util.Scanner;

public class ex5_ParseDatafromaURL 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter URL: ");
        String url = sc.nextLine();

        int protocolEnd = url.indexOf("://");
        String protocol = url.substring(0, protocolEnd);

        int domainStart = protocolEnd + 3;
        int pathStart = url.indexOf("/", domainStart);

        String domain;
        String path;

        if (pathStart == -1) 
        {
            domain = url.substring(domainStart);
            path = "/";
        } 
        else 
        {
            domain = url.substring(domainStart, pathStart);
            path = url.substring(pathStart);
        }
        System.out.println("Protocol: " + protocol);
        System.out.println("Domain: " + domain);
        System.out.println("Path: " + path);

    }
}
