class Solution {
    public boolean isPerfectSquare(int num) {
        long low = 1;
        long high = num;
        if(num == 1) return true;
        while(low < high){
            long mid = low + (high - low) / 2;
            if(mid * mid == num) return true;
            if((mid * mid) < num){
                low = mid + 1;
            }else{
                high = mid;
            }
        }
        return false;
    }
}