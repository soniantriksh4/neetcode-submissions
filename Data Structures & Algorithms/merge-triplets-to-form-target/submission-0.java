class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean first = false;//initially false because we haven't found any matching values.
        boolean second = false;
        boolean third = false;
        for ( int [] t : triplets){//enhanced loop check one by one each triplet
            if (t[0]> target[0]|| t[1] > target[1]|| t[2]> target [2]){
                continue;//It skips the current invalid triplet and moves to the next triplet.
            }
            if (t[0]== target[0]) first = true ;
             if (t[1]== target[1]) second = true;
              if (t[2]== target[2]) third =true;

        }
        return first && second && third;
    
    }
}
