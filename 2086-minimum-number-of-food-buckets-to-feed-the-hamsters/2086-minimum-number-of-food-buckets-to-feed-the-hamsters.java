class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;

        int lastAddedIdx = -1;
        
        for(int i = 0; i < hamsters.length(); i++) {
            if(hamsters.charAt(i) == 'H') {
                boolean canAddInLeft = i > 0 && hamsters.charAt(i-1) == '.' ;
                boolean canAddInRight = i+1 < hamsters.length() && hamsters.charAt(i+1) == '.';

                boolean canFeed = canAddInLeft || canAddInRight;
                if(!canFeed) {
                    return -1;
                }

                //don't add
                if(canAddInLeft && lastAddedIdx == i-1) {
                    continue;
                } else if(canAddInRight) {
                    lastAddedIdx = i + 1;
                } else {
                    lastAddedIdx = i - 1;
                }
                count++;
            }
        }
        return count;
    }
}