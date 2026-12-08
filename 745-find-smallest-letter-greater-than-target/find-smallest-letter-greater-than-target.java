class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int low = 0;
        int high = letters.length - 1;
        char ch = letters[0];

        while(low <= high){
            int mid = low + (high - low) / 2;
            if(letters[mid] > target){
                high = mid - 1;
                ch = letters[mid];
            }else{
                low = mid + 1;
            }
        }
        return ch;
    }
}