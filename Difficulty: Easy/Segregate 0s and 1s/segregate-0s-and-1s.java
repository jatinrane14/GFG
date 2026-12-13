class Solution {
    void segregate0and1(int[] arr) {
        // code here
        int left =0 ;
        int right = arr.length-1;
        while(left<right){
            while(arr[left]==0 && left<right){
                left++;
            }
            while(arr[right]==1 && right > left){
                right--;
            }
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
