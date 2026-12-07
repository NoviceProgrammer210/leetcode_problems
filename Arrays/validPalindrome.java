public class validPalindrome {

    public static boolean isValidPalindrome(String s) {
        int l = 0;
        char[] ch = s.toCharArray();
        int r = ch.length - 1;
        while (l < r) {
            if (!(ch[l] >= 'a' && ch[l] <= 'z') && !(ch[l] >= 'A' && ch[l] <= 'Z') && !(ch[l] >= '0' && ch[l] <= '9')) {
                l++;
                continue;
            }
            if (!(ch[r] >= 'a' && ch[r] <= 'z') && !(ch[r] >= 'A' && ch[r] <= 'Z') && !(ch[r] >= '0' && ch[r] <= '9')) {
                r--;
                continue;
            }
            if (ch[l] >= 'A' && ch[l] <= 'Z')
                ch[l] = (char) (ch[l] + 32);
            if (ch[r] >= 'A' && ch[r] <= 'Z')
                ch[r] = (char) (ch[r] + 32);
            if (ch[l] != ch[r])
                return false;
            l++;
            r--;
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "0P";
        System.out.println("The Above String is Palindrome : " + isValidPalindrome(s));
    }
}
