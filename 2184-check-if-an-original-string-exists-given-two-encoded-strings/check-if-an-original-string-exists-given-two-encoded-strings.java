
import java.util.*;

class Solution {
    int n, m;
    String s1, s2;
    HashSet<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();
        visited.clear();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        // Parse numbers from s1
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < n && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(k + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        // Parse numbers from s2
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < m && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        // s1 has extra wildcard characters
        if (diff > 0 && j < m && Character.isLetter(s2.charAt(j))) {
            if (dfs(i, j + 1, diff - 1)) {
                return true;
            }
        }

        // s2 has extra wildcard characters
        if (diff < 0 && i < n && Character.isLetter(s1.charAt(i))) {
            if (dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Both characters are actual letters
        if (diff == 0 && i < n && j < m
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {
            if (dfs(i + 1, j + 1, 0)) {
                return true;
            }
        }

        return false;
    }
}
