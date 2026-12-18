class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if ( hand.length % groupSize != 0){
            return false;//Write an if condition that checks whether hand.length is NOT divisible by groupSize.
        }
            Arrays.sort(hand);
            HashMap<Integer,Integer> map = new HashMap<>();
            for( int card: hand){
                map.put (card,map.getOrDefault(card,0) +1);
            }
            for ( int card : hand){
                if (map.get(card)== 0){
                    continue;
                }
                int count = map.get(card);
                for( int i = 0; i <groupSize;i++){
                    int currentCard =  card + i;
                    if ( map.getOrDefault(currentCard,0)< count){
                        return false;
                    }

                map.put(currentCard, map.get(currentCard) - count);
                }
            }
            return true;
        }
    }


