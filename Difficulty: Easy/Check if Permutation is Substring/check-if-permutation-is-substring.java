class Solution {

    boolean search(String txt, String pat) {
        // code here
        int n=txt.length();
                int m=pat.length();
                int[] freq1=new int[26];
                int[] freq2=new int[26];
                for(int i=0;i<m;i++){
                    freq1[pat.charAt(i)-'a']++;
                }
                for(int i=0;i<m;i++){
                    freq2[txt.charAt(i)-'a']++;
                }
                if(Arrays.equals(freq1,freq2)){
                    return true;
                }
                for(int i=m;i<n;i++){
                    freq2[txt.charAt(i)-'a']++;
                    freq2[txt.charAt(i-m)-'a']--;
                    if(Arrays.equals(freq1,freq2)){
                        return true;
                    }
                }
                return false;
        
    }
}