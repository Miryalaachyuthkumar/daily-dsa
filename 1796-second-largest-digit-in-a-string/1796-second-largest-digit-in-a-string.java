class Solution {
    public int secondHighest(String s) {
        Set<Integer> set = new HashSet<>();
        for(char x : s.toCharArray())
        {
            if(Character.isDigit(x))
            {
                int a = x-'0';
                set.add(a);
            }
        }
        if(set.size()<2)
        {
            return -1;
        }
        List<Integer> list = new ArrayList<>(set);

        Collections.sort(list);
        
        int ans = list.get(list.size()-2);
        return ans;
    }
}