class Solution {
    static String decToBinary(int n) {
        // code here
        StringBuilder res = new StringBuilder();
        while(n>0){
            int rem = n%2;
            n/=2;
            res.append(String.valueOf(rem));
        }
        if(n==1){
            res.append(String.valueOf(n));
        }
        return res.reverse().toString();
    }
}