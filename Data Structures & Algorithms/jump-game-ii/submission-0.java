class Solution {
    public int jump(int[] nums) {
        int jump = 0;
        int currentend  =0;
        int farthest =0;
        for ( int i = 0; i < nums.length -1; i++) {
            farthest = Math.max ( farthest , i + nums[i]);//update farthest
            if (i == currentend ){// check current boundary 
                jump++;// incerease jump
               currentend = farthest;// update current end
            }
            }
            return jump;
        }
    }

