class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }
        back(0, n, k, arr, result, new ArrayList<>());
        return result;
    }

    private static void back(int idx, int n, int k, int[] nums, List<List<Integer>> result, List<Integer> curr) {
        if(curr.size() == k){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=idx; i<nums.length; i++){
            curr.add(nums[i]);
            back(i+1, n, k, nums, result, curr);
            curr.remove(curr.size()-1);
        }
    }
}
