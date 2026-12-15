class Solution {
    public int leastInterval(char[] tasks, int n) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char x : tasks) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        int maxFreq = 0;
        int count = 0;
        for (int x : map.values()) {
            maxFreq = Math.max(maxFreq, x);
        }
        
        for (int x : map.values()) {
            if (x == maxFreq) {
                count++;
            }
        }
        int result = Math.max(tasks.length, (maxFreq - 1) * (n + 1) + count);
        return result;
    }
}
