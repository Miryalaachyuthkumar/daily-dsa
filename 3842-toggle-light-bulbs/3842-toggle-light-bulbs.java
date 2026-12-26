class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int i : bulbs)
        {
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(Map.Entry<Integer,Integer> m : map.entrySet())
        {
            if(m.getValue() % 2 != 0)
            {
                list.add(m.getKey());
            }
        }
        Collections.sort(list);
        return list;
    }
}