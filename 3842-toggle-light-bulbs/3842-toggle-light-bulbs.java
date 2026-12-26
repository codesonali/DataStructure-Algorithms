class Solution 
{
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        HashSet<Integer> set = new HashSet<>();

        for(int num:bulbs)
        {
            if(set.contains(num))
                set.remove(num);
            else
                set.add(num);
        }
        List<Integer> list=new ArrayList<>(set);
        Collections.sort(list);
        return list;
    }
}
// class Solution 
// {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
//     {
//         List<Integer> list=new ArrayList<>();
//         HashMap<Integer,Integer> map=new HashMap<>();
//         for(int num:bulbs)
//         {
//             map.put(num,map.getOrDefault(num,0)+1);
//         }
//         for(int num : map.keySet()) 
//         {
//             if(map.get(num) % 2 != 0) 
//                 list.add(num);
//         }
//         Collections.sort(list);
//         return list;
//     }
// }