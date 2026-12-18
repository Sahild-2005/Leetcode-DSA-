class Solution {

    void solve(int[] arr , int target , int index , ArrayList<Integer> curr ,ArrayList<List<Integer>> ans ){


        if(target<0) return;

        if(target==0) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=index;i<arr.length;i++){
            if(i>index && arr[i]==arr[i-1]){
                continue;
            }
            curr.add(arr[i]);
            solve(arr,target-arr[i],i+1,curr,ans);
            curr.remove(curr.size() - 1);

        }
    }
    
    public List<List<Integer>> combinationSum2(int[] arr, int target) {
        
        Arrays.sort(arr);

        ArrayList<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> curr = new ArrayList<>();
        solve(arr,target,0,curr,ans);

        return ans;

    }
}