class Solution {
    public int maxProduct(int[] nums) {
        int prefixProduct = 1;
        int maxProduct = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            prefixProduct *= nums[i];
            maxProduct = Math.max(maxProduct, prefixProduct);
            prefixProduct = prefixProduct == 0 ? 1 : prefixProduct;
        }

        int suffixProduct = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            suffixProduct *= nums[i];
            maxProduct = Math.max(maxProduct, suffixProduct);
            suffixProduct = suffixProduct == 0 ? 1 : suffixProduct;
        }
        return maxProduct;
    }
}