
class Solution {
    int[] p;

    int find(int x) {
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        p = new int[n];

        for (int i = 0; i < n; i++) p[i] = i;

        for (List<Integer> l : pairs) {
            int a = find(l.get(0));
            int b = find(l.get(1));
            p[a] = b;
        }

        Map<Integer, PriorityQueue<Character>> m = new HashMap<>();

        for (int i = 0; i < n; i++)
            m.computeIfAbsent(find(i), k -> new PriorityQueue<>()).add(s.charAt(i));

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++)
            ans.append(m.get(find(i)).poll());

        return ans.toString();
    }
}
