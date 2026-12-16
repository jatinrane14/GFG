class Solution {
    public int binaryToDecimal(String b) {
        // code here
        int decimal = 0;
        int power = 0;
        for(int i =b.length()-1;i>=0;i--){
            if(b.charAt(i) == '1')decimal+=1*Math.pow(2,power);
            power++;
        }
        return decimal;
    }
}