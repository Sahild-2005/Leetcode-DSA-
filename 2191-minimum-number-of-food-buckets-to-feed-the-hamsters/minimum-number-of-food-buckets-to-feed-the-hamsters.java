class Solution {
    public int minimumBuckets(String h) {
        int food =0;

        int n = h.length();
        int i=0;

      while(i<n){

            char ch = h.charAt(i);

            if(ch=='H'){
                if(i+1<n && h.charAt(i+1)=='.' ){
                    food= food+1;
                    i=i+3;
                }
                else if(i-1>=0 && h.charAt(i-1)=='.'){
                    food++;
                    i++;
                }
                else return -1;
            }
        else i++;

        }
        return food;
    }
}