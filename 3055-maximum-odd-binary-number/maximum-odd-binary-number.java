class Solution {
    public String maximumOddBinaryNumber(String s) {
        int zero = 0, one = 0;
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') {
                ans.append('0');
            } else
                one++;
        }

        while (one-- > 1) {
            ans.insert(0, '1');
        }
        ans.append('1');

        return ans.toString();

    }
}