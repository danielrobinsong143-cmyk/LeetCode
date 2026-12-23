class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> curr = new ArrayList<>();
        back(s, 0, new ArrayList<>(), result);
        return result;
    }

    private static void back(String s, int idx, List<String> curr, List<List<String>> result) {
        if (idx == s.length()) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int i = idx; i < s.length(); i++) {
            String str = s.substring(idx, i + 1);
            if (isPal(str)) {
                curr.add(str);
                back(s, i + 1, curr, result);
                curr.remove(curr.size() - 1);
            }
        }
    }

    private static boolean isPal(String str) {
        int i = 0;
        int j = str.length() - 1;
        while (i <= j) {
            if (str.charAt(i) != str.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}