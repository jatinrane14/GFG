
class Solution {
    public int missingNumber(int[] arr) {
        Arrays.sort(arr);

        int missing = 1;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == missing) {
                missing++;
            }
            else if (arr[i] > missing) {
                break;
            }
        }

        return missing;
    }
}
