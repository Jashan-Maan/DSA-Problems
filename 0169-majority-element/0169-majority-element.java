class Solution {
    // Boyer-Moore Voting: cancel out different pairs, majority survives.
    // vote=0 means no current candidate → pick new one.
    // Works because majority appears >n/2 times, can't be fully cancelled.
    // O(n) time, O(1) space. Need second pass if majority not guaranteed.
    public int majorityElement(int[] nums) {
        int vote = 0;
        int maj = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (maj == nums[i]) {
                vote++;
            } else if (vote > 0) {
                vote--;
            } else {
                maj = nums[i];
            }
        }
        return maj;
    }
}