class Solution {
    public String replaceDigits(String s) {
        char[] ch = s.toCharArray();
        for (int i = 1; i < ch.length; i += 2) {
            int inc = ch[i] - '0';
            char newChar = (char) (ch[i - 1] + inc);
            ch[i] = newChar;
        }

        return new String(ch);
    }
}