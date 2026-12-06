import java.util.Arrays;
import java.util.HashMap;

public class vaildAnagram {

    public static boolean sortingSolution(String s, String t) {
        char[] ch1 = s.toCharArray();
        char[] ch2 = t.toCharArray();
        if (ch1.length != ch2.length)
            return false;
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        for (int i = 0; i < ch2.length; i++) {
            if (ch1[i] != ch2[i])
                return false;
        }
        return true;
    }

    public static boolean optimalSolution(String s, String t) {
        char[] ch1 = s.toCharArray();
        char[] ch2 = t.toCharArray();
        if (ch1.length != ch2.length)
            return false;
        HashMap<Character, Integer> hm = new HashMap<>();
        for (int i = 0; i < ch1.length; i++) {
            hm.put(ch1[i], hm.getOrDefault(ch1[i], 0) + 1);
            hm.put(ch2[i], hm.getOrDefault(ch2[i], 0) - 1);
        }
        for (Integer i : hm.values()) {
            if (i != 0)
                return false;
        }
        return true;
    }

    public static boolean charMapping(String s, String t) {
        char[] chMap = new char[126];
        char[] ch1 = s.toCharArray();
        char[] ch2 = t.toCharArray();
        if (ch1.length != ch2.length)
            return false;
        for (int i = 0; i < ch1.length; i++) {
            chMap[ch1[i] - 'a']++; // Add -'a' to Convert to Lower Case Charecter
            chMap[ch2[i] - 'a']--;
        }

        for (int i = 0; i < chMap.length; i++) {
            if (chMap[i] != 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "aabb";
        String t = "abbb";
        System.out.println("Strings is Anagram : " + charMapping(s, t));
    }
}
