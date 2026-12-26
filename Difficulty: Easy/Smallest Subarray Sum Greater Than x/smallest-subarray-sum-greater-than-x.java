class Solution {
    public int smallestSubWithSum(int[] arr, int x) {
        // code here
        int n = arr.length;
        int left = 0;
        int right = 0;
        int minL = Integer.MAX_VALUE;
        int sum = arr[0];
        while(left <=right && right < n){
            if(sum>x){
                minL = Math.min(minL,(right-left)+1);
                sum-=arr[left];
                left++;
            }else{
                right++;
                if(right<n) sum+=arr[right];
            }
        }
        return minL==Integer.MAX_VALUE?0:minL;
    }
}