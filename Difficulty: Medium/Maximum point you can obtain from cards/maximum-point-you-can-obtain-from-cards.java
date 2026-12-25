class Solution {
    public int maxScore(int[] cardPoints, int k) {
        // code here.
        int currScore = 0;
        int max = 0;
        for(int i =0;i<k;i++){
            currScore+=cardPoints[i];
        }
        max = currScore;
        int r = cardPoints.length-1;
        for(int i = k -1;i>=0;i--,r--){
            currScore-=cardPoints[i];
            currScore+=cardPoints[r];
            max = Math.max(currScore,max);
        }
        return max;
    }
}