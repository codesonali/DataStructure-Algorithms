
class Solution {
    public List<String> summaryRanges(int[] nums) {

        List<String> result = new ArrayList<>();

        int start = 0;

        for (int i = 0; i < nums.length; i++) {

            // Check if current range has ended
            if (i == nums.length - 1 ||
                nums[i + 1] != nums[i] + 1) {

                // Single element range
                if (start == i) {
                    result.add(String.valueOf(nums[start]));
                }

                // Multiple element range
                else {
                    result.add(nums[start] + "->" + nums[i]);
                }

                // Start a new range
                start = i + 1;
            }
        }

        return result;
    }
}
