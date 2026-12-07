/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        ArrayList <Integer> arraylist=new ArrayList<>();
        for(ListNode list:lists){
            while(list!=null){
                arraylist.add(list.val);
                list=list.next;
            }
        }
        Collections.sort(arraylist);
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        for(int val:arraylist){
            curr.next=new ListNode(val);
            curr=curr.next;
        }
        return dummy.next;
    }
}