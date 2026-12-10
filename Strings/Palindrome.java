package Strings;

public class Palindrome {
    public static void main(String[] args) {
        String s1="aabaa";
        char[]ch=s1.toCharArray();
        int i=0;
        int j=s1.length()-1;
        boolean isPalindrome=true;

        while(i<j)
        {
            if(ch[i]!=ch[j])
            {
                isPalindrome=false;
                break;
            }
            else
            {
                i++;
                j--;
            }
            
        }
        if(isPalindrome)
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not Palindrome");
        }
    }
}
