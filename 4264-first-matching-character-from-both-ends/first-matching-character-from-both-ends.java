class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length()-1;
        int n = s.length();

        while(left<=right){
            if(s.charAt(left)==s.charAt(n-left-1)){
                return left;
            }
            left++;
            right--;
        }
        return -1;
    }
}