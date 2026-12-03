class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] arr = new int[nums.length];
        int i=0;
        int j=nums.length-1;
        int k=nums.length-1;
        while(i<=j){
            int a = nums[i]*nums[i];
            int b = nums[j]*nums[j];
            if(a>b){
                arr[k] = a;
                i++;
                k--;
            }else{
                arr[k] = b;
                j--;
                k--;
            }
        }
        return arr;
    }
}