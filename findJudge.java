class Solution {
    public int findJudge(int n, int[][] trust) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int res = -1;
        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < trust.length; i++){
            int connection = trust[i][1];
            adj.get(connection).add(trust[i][0]);
        }
        for(int i = 1; i <= n; i++){
            if(adj.get(i).size() == n-1){
                res = i;
                for(int j = 1; j <= n; j++){
                    if(adj.get(j).contains(res))res = -1;
                }
            }
        }
        return res;
    }
}
