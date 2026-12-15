class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int majority = n/2;
        int number = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
            
          if(map.get(nums[i]) > majority) { 
            number = nums[i];
          }
        }
        return number;
    }
}