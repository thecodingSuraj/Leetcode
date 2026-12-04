class Solution {
    public int removeDuplicates(int[] nums) {
        int sunakshi = 0;
        for (int suraj : nums) {
            if (sunakshi < 2 || suraj != nums[sunakshi - 2]) {
                nums[sunakshi] = suraj;
                sunakshi++;
            }
        }
        return sunakshi;
    }
}