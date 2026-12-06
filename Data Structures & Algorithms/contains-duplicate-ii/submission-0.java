class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
         int n = nums.length;
        int i=0;
        int j=0;

        HashSet<Integer> set = new HashSet<>();
        
        while(j<n) {
         if(!set.contains(nums[j])) {
             set.add(nums[j]);
             j++;
         } else {
            if(nums[i] == nums[j] && Math.abs(i-j) <= k) {
                return true;
            } else {
                set.remove(nums[i]);
                i++;
            }
         }
        }

    return false;
    
    }
}