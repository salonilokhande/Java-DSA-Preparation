package Strings;
import java.util.*;

public class OccurOnceChar {

    public static Character findFirstNonRepeating(String str) {

        if (str == null || str.isEmpty()) {
            return null;
        }

        Map<Character, Integer> map = new HashMap<>();

        for (char c : str.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : str.toCharArray()) {
            if (map.get(c) == 1) {
                return c;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        String str = "swiss";

        System.out.println(findFirstNonRepeating(str));
    }
}
