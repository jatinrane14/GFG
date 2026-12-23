class CheckBit {
    private static String convertToBase2(int n){
        StringBuilder b = new StringBuilder();
        while(n>0){
            int rem = n%2;
            n/=2;
            b.append(rem);
        }
        return b.toString();
    }
    static boolean checkKthBit(int n, int k) {
        // code here
        String binary = convertToBase2(n);
        if(k >= binary.length()){
            return false;
        }
        return binary.charAt(k) == '1';
    }
}