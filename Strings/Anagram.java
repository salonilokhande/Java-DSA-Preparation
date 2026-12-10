package Strings;
import java.util.*;
public class Anagram {
    public static void main(String[] args) {
        String s1="sameer";
        String s2="ameers";

        char[]ch1=s1.toCharArray();
        char[]ch2=s2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        if(Arrays.equals(ch1,ch2))
        {
            System.out.println("Anagrams");
        }
        else
        {
            System.out.println("Not Anagrams");
        }
    }
}
