class Solution {
    public int findMin(int[] nums) {
        int min = Integer.MAX_VALUE;
        int n = nums.length;
        int low = 0;
        int high = n-1;

        while(low<=high) {
            int mid = low + (high-low)/2;
            min = Math.min(nums[mid],min);
          
          if(nums[high] > nums[mid]) {
            high = mid-1;
          } else{
            low = mid+1;
          }

        }
        return min;
    }
}
