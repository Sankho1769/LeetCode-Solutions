import java.util.*;

class Solution {
    private int[] parent, size;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void unite(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return;
        if (size[ra] < size[rb]) {
            int t = ra; ra = rb; rb = t;
        }
        parent[rb] = ra;
        size[ra] += size[rb];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        size = new int[n];
        Arrays.fill(size, 1);
        for (int i = 0; i < n; i++) parent[i] = i;
        for (List<Integer> p : pairs) unite(p.get(0), p.get(1));

        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        }
        char[] res = s.toCharArray();
        for (List<Integer> idxs : groups.values()) {
            int[] charCount = new int[26];
            for (int idx : idxs) charCount[s.charAt(idx) - 'a']++;
            int charIdx = 0;
            for (int c = 0; c < 26; c++) {
                while (charCount[c] > 0) {
                    res[idxs.get(charIdx++)] = (char) ('a' + c);
                    charCount[c]--;
                }
            }
        }
        return new String(res);
    }
}
