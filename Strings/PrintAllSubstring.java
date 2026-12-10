package Strings;
import java.util.*;
/**
 * PrintAllSubstring
 */
public class PrintAllSubstring {

    public static void main(String[] args) {
        String s="gopi";
        for(int i=0;i<s.length();i++)
        {
            for(int j=i;j<s.length();j++)
            {
                System.out.println(s.substring(i,j+1)+" ");
            }
        }
    }
}