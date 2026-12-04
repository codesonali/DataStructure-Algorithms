class Solution {
    public int firstMatchingIndex(String s) 
    {
        int idx=-1;
        int left=0;
        int right=s.length()-1;

        while(left<=right)
        {
            if(s.charAt(left)==s.charAt(right))
            {
                idx=left;
                break;
            }
            left++;
            right--;
        }
        return idx;

    }
}