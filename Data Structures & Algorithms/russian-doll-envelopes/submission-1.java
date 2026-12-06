class Solution {
    public int maxEnvelopes(int[][] envelopes) {

        Arrays.sort(envelopes, (a,b)->{
            int cmp = Integer.compare(a[0], b[0]);

            if(cmp != 0){
                return cmp;
            }

            return Integer.compare(b[1], a[1]);
        });

        int[] res = new int[envelopes.length];

        Arrays.fill(res, 1);

        for(int i=0; i<envelopes.length; i++){

            for(int j=i+1; j<envelopes.length; j++){

                int[] small = envelopes[i];
                int[] big = envelopes[j];

                if(big[0] > small[0] && big[1] > small[1]){
                    res[j] = Math.max(res[j], res[i] + 1);
                }
            }
        }

        int result = 0;

        for(int r: res){
            result = Math.max(result, r);
        }

        return result;
    }
}