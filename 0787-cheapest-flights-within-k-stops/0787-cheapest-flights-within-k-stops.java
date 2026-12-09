class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        int[] res = new int[n];
        Arrays.fill(res, 100000000);

        res[src] = 0;

        for(int i = 0; i <= k; i++){
            int[] tmp = res.clone();

            for(int j = 0; j < flights.length; j++){
                int s = flights[j][0];
                int d = flights[j][1];
                int w = flights[j][2];

                if(res[s] != 100000000 && tmp[d] > res[s] + w){
                    tmp[d] = res[s] + w;
                }
            }
            res = tmp;
        }
        if(res[dst] == 100000000){
            return -1;
        }
        
        return res[dst];
    }
}