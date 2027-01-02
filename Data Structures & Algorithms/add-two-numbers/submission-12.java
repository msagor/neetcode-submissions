
//re-implementatiom test
    //failed - 1/1/27
    //passed - 1/2/27


//re-implementation test 1/2/27
//baically think of pointer as a cap of a pen and dummy as a pen+cap
    //the pointer pointing to the dummy pen, pointer.next means the dummy pens cap pointing to the next pen
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        
        //create a pointer, create a dummy, point the pointer to the dummy
        ListNode pointer;
        ListNode dummy = new ListNode(-1);
        pointer = dummy;

        //carry
        int carry = 0;

        //conditional
        while(l1!=null || l2!=null || carry!=0){

            //null check
            if(l1==null){
                l1 = new ListNode(0);
            }

            //null check
            if(l2==null){
                l2 = new ListNode(0);
            }

            //do sum
            int sum = l1.val + l2.val + carry;
            int d = sum % 10;
            int c = sum / 10;
            carry = c;

            ListNode newNode = new ListNode(d);
            pointer.next = newNode;
            pointer = newNode;

            l1 = l1.next;
            l2 = l2.next;
        }

        return dummy.next;
    }
}


/*
//solution from chatgpt that is easy to understand
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        int carry = 0;

        while(l1 != null || l2 != null || carry != 0){

            int sum = carry;

            //add value from first list
            if(l1 != null){
                sum += l1.val;
                l1 = l1.next;
            }

            //add value from second list
            if(l2 != null){
                sum += l2.val;
                l2 = l2.next;
            }

            //calculate digit and carry
            int digit = sum % 10;
            carry = sum / 10;

            //append digit to result
            ListNode nextNode = new ListNode(digit);
            current.next = nextNode;
            current = nextNode;
        }

        return dummy.next;
    }
}
*/


/*
//my originla hacky implementatio which works
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        //implemented myself without help of AI
        //so they reversed the LL so that a number 321 is actually organized as 1 -> 2 -> 3 order
        //this is good so that they are bsically giving us access to the ones digits first,

        //variable to keep track of carry
        int carry = 0;

        //resultant head
        ListNode resHead = null;

        //head that moves forward in every iteration
        ListNode head = null;

        //while loop iteration
        int iteration = 0;

        //an empty dummy listnode
        ListNode dummy = new ListNode(0, null);

        while(l1!=null && l2!=null){
            
            if(iteration==0){
                //init head for this iteration
                head = new ListNode();
                resHead=head;
                iteration++;
            }else{
                //for every iteration this is where we move head forward
                //we assign a new node for next
                //move the head forward now
                head.next = new ListNode();
                head = head.next;
                iteration++;
            }

            //get sum
            int sum = l1.val + l2.val + carry;

            //check if sum is two digits
            if(Integer.toString(sum).length()==2){
                //sum is 10, 11, 12, 13, 14, 15, 16, 17 or 18
                //we take the ones digit and carry the tens digit
                //for example, for 18, we take 8, and carry 1
                head.val = Integer.parseInt(String.valueOf(Integer.toString(sum).charAt(1)));

                //assign carry
                carry = sum/10;
                //carry = Integer.parseInt(String.valueOf(Integer.toString(sum).charAt(0)));
            
            }else{
                //sum is 0, 1, 2, 3, 4, 5, 6, 7, 8, 9
                head.val = Integer.parseInt(String.valueOf(Integer.toString(sum).charAt(0)));

                //reset carry
                carry = 0;
            }

            //move l1 and l2
            l1 = l1.next;
            l2 = l2.next;

            //check if any of the LL is now null aka reached the end
            if(l1==null && l2!=null){
                l1 = dummy;
            }else if(l1!=null && l2==null){
                l2 = dummy;
            }else if(l1==null && l2==null){
                //coming here means we need to break the while loop
                //before doing that we need to take care of carry
                //check if carry has value
                if(carry!=0){
                    head.next = new ListNode();
                    head = head.next;
                    head.val = carry;
                }
                break;
            }

        }

        return resHead;
        
    }

}
*/