class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;

        int i = 0;
        while(i < n){
            if(hamsters.charAt(i) == 'H'){
                char left = i-1 < 0 ? '!' : hamsters.charAt(i-1);
                char right = i+1 >= n ? '!' : hamsters.charAt(i+1);
                if(right == '.'){
                    ans++;
                    i = i+3;
                }
                else if(left == '.'){
                    ans++;
                    i++;
                }
                else{
                    return -1;
                }
            }
            else i++;
        }

        return ans;
    }
}