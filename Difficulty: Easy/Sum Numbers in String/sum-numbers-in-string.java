class Solution {
    public static int findSum(String s) {
        // code here
        int sum=0;
        int num=0;
        for(int i =0;i<s.length();i++){
            if(Character.isLetter(s.charAt(i))) {
                continue;
            }else{
                num = Integer.parseInt(String.valueOf(s.charAt(i)));
            }
            i++;
            while(i < s.length() && !Character.isLetter(s.charAt(i))){
                int curr = Integer.parseInt(String.valueOf(s.charAt(i)));
                num*=10;
                num+= curr;
                i++;
            }
            sum+=num;
            num=0;
        }
        return sum;
    }
}