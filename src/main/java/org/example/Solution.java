package org.example;

import java.util.List;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();

        int[] nums1 = {1,2,4};
        int[] nums2 = {1,3,4,5,6,7};

        ListNode list1 = s.listNodeBuilder(nums1);
        ListNode list2 = s.listNodeBuilder(nums2);

        s.mergeTwoLists(list1, list2);
    }

//    List Node Example
//    public class ListNode {
//        int val;
//        ListNode next;
//        ListNode() {}
//        ListNode(int val) { this.val = val; }
//        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode mergedList = null;
        ListNode currentNode = new ListNode();

        if(list1 == null && list2 == null){
            return null;
        } else if(list1 == null){
            return list2;
        } else if(list2 == null){
            return list1;
        }


        while(true) {
            if (list1.val <= list2.val) {
                currentNode.val = list1.val;
                list1 = list1.next;
                if(list1 == null) {
                    currentNode.next = list2;
                    break;
                }
            } else {
                currentNode.val = list2.val;
                list2 = list2.next;
                if(list2 == null) {
                    currentNode.next = list1;
                    break;
                }
            }

            currentNode.next = new ListNode();
            if(mergedList == null){
                mergedList = currentNode;
            }
            currentNode = currentNode.next;
        }
        return mergedList;
    }

    public ListNode listNodeBuilder(int[] nums){
        ListNode current = null;
        ListNode previous = null;

        for(int i = nums.length-1; i>=0; i--){
            int n = nums[i];
            if(current == null) {
                current = new ListNode(n);
                previous = current;
            } else {
                current = new ListNode(n, previous);
                previous = current;
            }
        }
        return current;
    }
}