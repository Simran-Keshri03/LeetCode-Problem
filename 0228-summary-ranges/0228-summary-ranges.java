import java.util.*;

class Solution {

    public List<String> summaryRanges(int[] nums) {
        List<String> ans = new ArrayList<>();
        int i = 0;
        while (i < nums.length) {
            int start = nums[i];
            // Move while consecutive
            while (i + 1 < nums.length &&
                   nums[i] + 1 == nums[i + 1]) {
                i++;
            }
            int end = nums[i];
            // Single element
            if (start == end) {
                ans.add(start + "");
            }
            // Range
            else {
                ans.add(start + "->" + end);
            }
            i++;
        }

        return ans;
    }
}