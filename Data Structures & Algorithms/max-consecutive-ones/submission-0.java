class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int temp = 0;
        int result = 0;

        for (int i : nums){
            if (i == 1){
                temp++;
                result = Math.max(temp, result);
            }else{
                temp = 0;
                result = Math.max(temp, result);
            }
        }

        return result;
    }
}