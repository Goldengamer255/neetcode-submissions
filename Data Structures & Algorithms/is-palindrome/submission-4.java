class Solution {
    public boolean isPalindrome(String s) {
        s = s.replace(" ", "");
        char [] chars = s.toLowerCase().toCharArray();

        System.out.println(chars);

        int i = 0;
        int j = chars.length - 1 - i;

        while (i <= j) {
            if (!Character.isLetterOrDigit(chars[i])) {
                i++;
                continue;
            }

            if (!Character.isLetterOrDigit(chars[j])) {
                j--;
                continue;
            }

            System.out.println(chars[i]);
            System.out.print(chars[j]);

            if (chars[i] != chars[j]) {
                return false;
            }
            
            i++;
            j--;

        }

        return true;
    }
}
