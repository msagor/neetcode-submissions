//did entirely myself
//do not pull two char in one iteration
//see my prev implementation below that does not work

//Do Reorganize String before this - https://neetcode.io/problems/reorganize-string/question
class Solution {
    public String longestDiverseString(int a, int b, int c) {
        String res = "";

        PriorityQueue<Object[]> pq = new PriorityQueue<>(
            (x,y) -> Integer.compare((int)y[1], (int)x[1])
        );

        Object[] a_item = new Object[]{'a', a};
        Object[] b_item = new Object[]{'b', b};
        Object[] c_item = new Object[]{'c', c};

        if(a!=0){pq.offer(a_item);}
        if(b!=0){pq.offer(b_item);}
        if(c!=0){pq.offer(c_item);}

        while(!pq.isEmpty()){
            //get the item with most freq
            Object[] item = pq.poll();

            System.out.println("handling item - " + item[0] + " freq - " + item[1]);

            //check if the res already have last two char as item
            if(
                res.length()>=2 && 
                res.charAt(res.length()-1)==(char)item[0] &&
                res.charAt(res.length()-2)==(char)item[0]
            ){
                //we cannot use this item
                if(!pq.isEmpty()){

                    //so we pull from pq again
                    Object[] item1 = pq.poll();

                    System.out.println("we cannot use item - " + item[0] + " so we poll again - " + item1[0]);

                    res = res + (char)item1[0];
                    item1[1] = (int)item1[1]-1;

                    //then push both items back in pq
                    if((int)item[1]>0){pq.offer(item);}
                    if((int)item1[1]>0){pq.offer(item1);}


                }else{
                    break;
                }
            }else{
                //we can use this item
                res = res + (char)item[0];
                item[1] = (int)item[1]-1;

                //and push it back to pq
                if((int)item[1]>0){
                    pq.offer(item);
                }


            }
        }

        return res;
    }
}