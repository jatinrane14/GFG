class Solution {
    public ArrayList<Integer> minAnd2ndMin(int[] arr) {
        // code here
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for(int i =0;i<arr.length;i++){
            if(arr[i] < smallest){
                secondSmallest = smallest;
                smallest = arr[i];
            } else if(arr[i] < secondSmallest && arr[i]!=smallest ){
                secondSmallest = arr[i];
            }
        }
        ArrayList<Integer> res = new ArrayList<>();
        if(secondSmallest == Integer.MAX_VALUE){
            res.add(-1);
            return res;
        }
        res.add(smallest);
        res.add(secondSmallest);
        return res;
    }
}
