class Solution {
    public boolean canJump(int[] nums) {
     int maxReach = 0;  
     for ( int i =0; i< nums.length;i++){
        if ( i > maxReach) {// condition that prevnt from unreachable position
            return false;
        }
maxReach = Math.max (maxReach , i+ nums[i]);//update maxreach formula 
     }
      return true;
    }
}
