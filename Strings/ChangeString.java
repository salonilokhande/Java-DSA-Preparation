package Strings;
import java.util.*;
public class ChangeString {
    public static void main(String[] args) {
        String s1="AaaBB";

        if(s1!=null && !s1.isEmpty())
        {
            if(Character.isUpperCase(s1.charAt(0)))
            {
                System.out.println(s1.toUpperCase());
            }
            else
            {
                System.out.println(s1.toLowerCase());
            }
        }
    }
}
