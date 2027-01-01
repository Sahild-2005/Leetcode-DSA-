class Solution {
    public List<Integer> majorityElement(int[] arr) {
        
        List<Integer> ans = new ArrayList<>();

        HashMap<Integer,Integer> map = new HashMap<>();

        int n = arr.length;

        for(int i=0;i<n;i++){
            int freq = map.getOrDefault(arr[i],0);

            map.put(arr[i],freq+1);

        }

        map.forEach((key, value) -> {
    if(value>n/3) ans.add(key);
});

return ans;
    }
}