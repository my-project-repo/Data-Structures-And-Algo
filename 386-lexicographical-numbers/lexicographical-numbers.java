import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<String> l = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            l.add(Integer.toString(i));
        }
        Collections.sort(l);
        for (String s : l) ans.add(Integer.parseInt(s));
        return ans;
    }
}