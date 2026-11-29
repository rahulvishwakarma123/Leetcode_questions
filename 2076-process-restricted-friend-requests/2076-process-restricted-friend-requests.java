class Solution {
    public int[] parent;
    public int[] rank;

    public int find(int x){
        if(x == parent[x]){
            return x;
        }

        parent[x] = find(parent[x]);

        return parent[x];
    }

    public void union(int x, int y){
        int parx = find(x);
        int pary = find(y);

        if(rank[pary] > rank[parx]){
            parent[parx] = pary;
        }
        else if(rank[parx] > rank[pary]){
            parent[pary] = parx;
        }else{
            parent[pary] = parx;
            rank[parx]++;
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];


        // initially everyone is parent of itself
        for(int i = 0; i < n; i++){
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];
        int i = 0;

        // har ek req par bari bari se jayenge
        for(int[] req : requests){
            int u = req[0];  
            int v = req[1];  

            // find the root/parent of the both numbers
            int rootU = find(u);
            int rootV = find(v);

            boolean canBeFriends = true;

            // if they are already friends then move on
            if(rootU == rootV){
                result[i] = canBeFriends;
                i++;
                continue;
            }

            // check the restrictions
            for(int[] res: restrictions){
                int rootX = find(res[0]);
                int rootY = find(res[1]);

                // if restrictions parents and reqest parents are same, can't be friends
                if((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)){
                    canBeFriends = false;
                    break;
                }
            }

            // if they can be friends, union.
            if(canBeFriends){
                union(u, v);
            }

            result[i] = canBeFriends;
            i++;
        }

        return result;
    }
}