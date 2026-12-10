package Strings;
import java.util.*;

class CountFreq{
public static void main(String[] args) {
    String name="aasasvvvvvuuuullll";
    char[]arr=name.toCharArray();
    HashMap<Character,Integer>map=new HashMap<>();

    for(char c:arr)
    {
      map.put(c,map.getOrDefault(c,0)+1);
    }

    System.out.println(map);
}
}