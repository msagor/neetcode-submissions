//from LeetCode
class Solution {
    public int minDeletion(String s, int k) {

        //first, init map and PQ
        Map<Character, Integer> map = new HashMap<>();
        PriorityQueue<String[]> pq = new PriorityQueue<>((a,b)->{
            return Integer.compare(Integer.parseInt(a[1]), Integer.parseInt(b[1])); //ASC by second index
        });

        //second, get the character freq count
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);

            //populate map
            map.merge(c, 1, Integer::sum);
        }

        //third, populate PQ
        for(char c: map.keySet()){
            String cs = String.valueOf(c);
            String is = Integer.toString(map.get(c));

            String[] item = new String[]{cs, is};

            pq.offer(item);
        }

        //fourth, check if map keyset size gretaer than k
        if(map.keySet().size()<=k){
            return 0;
        }else{
            int diff = map.keySet().size() - k;

            int total = 0;

            for(int i=0; i<diff; i++){
                total = total + Integer.parseInt(pq.poll()[1]);
            }

            return total;
        }

    }
}
