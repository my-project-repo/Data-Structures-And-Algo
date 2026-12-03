class Solution {
    public String maximumOddBinaryNumber(String s) {
        int zero = 0, one = 0;
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1')
                one++;
            else
                zero++;
        }

        while (one-- > 1)
            ans.insert(0, '1');
        while (zero-- > 0)
            ans.append('0');
        ans.append('1');

        return ans.toString();

    }
}