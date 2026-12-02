// class Solution {
//     public boolean containsDuplicate(int[] nums) 
//     {
//         HashMap<Integer,Integer> map=new HashMap<>();
//         for(int i=0;i<nums.length;i++)
//         {
//             map.put(nums[i],map.getOrDefault(nums[i],0)+1);
//             if(map.get(nums[i])>1)
//             {
//                 return true;
//             }
//         }
//         return false;

//     }
// }
class Solution
{
    public boolean containsDuplicate(int[] nums)
    {
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums)
        {
            if(!set.add(num))
            {
                return true;
            }
        }
        return false;
    }
}