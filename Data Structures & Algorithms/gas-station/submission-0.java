class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalgas = 0;
        int start = 0;
        int totalcost = 0;
        int currenttank =0;
        for ( int i = 0; i<gas.length; i++){
            totalgas += gas[i];//add petrol available
            totalcost += cost[i];//add total travel Cost
            currenttank += gas[i] - cost[i];// calculate remaninig petrol
            if (currenttank < 0) {
                start = i + 1;
                currenttank = 0;
            }
        }

        if (totalgas < totalcost) {
            return -1;
        }

        return start;
    }
}
        
    

