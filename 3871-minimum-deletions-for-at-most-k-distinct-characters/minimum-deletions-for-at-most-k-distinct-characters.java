class Solution {
    public int minDeletion(String s, int k) {
        
        int n = s.length();

        // HashMap<Character,Integer> map = new HashMap<>();

        // for(int i=0;i<n;i++){
        //         char ch = s.charAt(i);

        //       int freq =  map.getOrDefault(ch,0);

        //       map.put(ch,freq+1);
        // }

        // freq array 

        int[] arr = new int[26];


        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
         int index =ch-'a';
            arr[index]=arr[index] + 1;
        }

        Arrays.sort(arr);

       int distinct = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                distinct = distinct + 1;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int toRemove = distinct - k;
        int deletions = 0;
        int removed = 0;

        for (int i = 0; i < arr.length && removed < toRemove; i++) {
            if (arr[i] > 0) {
                deletions = deletions + arr[i];
                removed = removed + 1;
            }
        }

        return deletions;

    }
}