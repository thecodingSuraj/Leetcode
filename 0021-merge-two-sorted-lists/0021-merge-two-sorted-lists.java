
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode suraj = new ListNode(0);
        ListNode sunakshi = suraj;

        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {
                sunakshi.next = list1;
                list1 = list1.next;
            } else {
                sunakshi.next = list2;
                list2 = list2.next;
            }

            sunakshi = sunakshi.next;
        }

        if (list1 != null) {
            sunakshi.next = list1;
        } else {
            sunakshi.next = list2;
        }

        return suraj.next;
    }
}
