class Solution {
    public int[] searchRange(int[] nums, int target) {
        int s = 0, e = nums.length - 1, mid;
        int f = -1, l = -1;
        while (s <= e) {
            mid = s + (e - s) / 2;
            if (nums[mid] == target) {
                f = mid;
                e = mid - 1;
            } else if (nums[mid] < target) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
        s = 0;
        e = nums.length - 1;
        while (s <= e) {
            mid = s + (e - s) / 2;
            if (nums[mid] == target) {
                l = mid;
                s = mid + 1;
            } else if (nums[mid] < target) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
        return new int[]{f ,l};
    }
}