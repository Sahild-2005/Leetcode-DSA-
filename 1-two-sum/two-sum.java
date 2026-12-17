class Solution {
    public int[] twoSum(int[] arr, int target) {

        HashMap<Integer,Integer> map = new HashMap<>();

        int n = arr.length;

         for (int i=0;i<n;i++) {
            map.put(arr[i],i);            
        }

        int[] ans  = new int[2];

        for(int i=0;i<n;i++){
            int left = target-arr[i];
        if(map.containsKey(left) && map.get(left) != i){
            ans[0] = i;
            ans[1] = map.get(left);
            break;
        }
        } 
        
        return ans;
    }
}