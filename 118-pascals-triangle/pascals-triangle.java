class Solution {
    public List<Integer> fun(int index, List<Integer> prev) {
        List<Integer> list = new ArrayList<>();
        if (index == 1) {
            list.add(1);
            return list;
        }
        if (index == 2) {
            list.add(1);
            list.add(1);
            return list;
        }

        int n = prev.size();
        list.add(prev.get(0));

        for (int i = 0; i < n - 1; i++) {
            list.add(prev.get(i) + prev.get(i + 1));
        }

        list.add(prev.get(n - 1));
        return list;
    }

    public List<List<Integer>> generate(int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> prev = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            prev = fun(i, prev);
            ans.add(prev);
        }

        return ans;
    }
}
