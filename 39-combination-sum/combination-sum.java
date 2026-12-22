class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        back(0, 0, candidates, target, result, new ArrayList<>());
        return result;
    }

    private static void back(int idx, int sum, int[] candidates, int target, List<List<Integer>> result,
            List<Integer> curr) {
        if (sum == target) {
            result.add(new ArrayList<>(curr));
            return;
        }
        if (idx >= candidates.length || sum > target) {
            return;
        }
        curr.add(candidates[idx]);
        back(idx, sum + candidates[idx], candidates, target, result, curr);
        curr.remove(curr.size() - 1);
        back(idx + 1, sum, candidates, target, result, curr);
    }
}
