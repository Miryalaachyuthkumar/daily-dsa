class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<edges.length;i++)
        {
            for(int j = 0;j<2;j++)
            {
                map.put(edges[i][j],map.getOrDefault(edges[i][j],0)+1);
            }
        }
        int max = Integer.MIN_VALUE;
        int ans = 0;
        for(Map.Entry<Integer,Integer> mp : map.entrySet())
        {
            if(mp.getValue()>max)
            {
                max = mp.getValue();
                ans = mp.getKey();
            }
        }
        return ans;
    }
}