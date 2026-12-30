class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        List<String> list = new ArrayList<>();
        
        for(String x : arr)
        {
            int c = 0;
            for(int i = 0;i<n;i++)
            {
                String s = arr[i];
                if(x.equals(s))
                {
                    c++;
                    
                }
                
            }
            if(c == 1)
            {
                 list.add(x);
            }
        }
        if(list.size()<k)
        {
            return "";
        }
        String ans = list.get(k-1);
        return ans;

    }
}