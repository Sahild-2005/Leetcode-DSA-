class Solution {
    public long appealSum(String s) {
        int n = s.length();
        Map<Character, Integer> last = new HashMap<>();
        long result = 0;

        for (int i=0;i<n;i++) {
            char ch = s.charAt(i);
            int prevIndex=last.getOrDefault(ch, -1);

            long leftStart = i - prevIndex;
            long rightEnd = n - i;

            result += leftStart * rightEnd;
            last.put(ch, i);
        }

        return result;
    }
}