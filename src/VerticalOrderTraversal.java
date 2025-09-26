//import java.util.*;
//
//public class VerticalOrderTraversal {
//    public ArrayList<ArrayList<Integer>> verticalOrderTraversal(TreeNode A) {
//
//        if(A == null)
//            return null;
//
//        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
//        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
//        PriorityQueue<ListNode> pq = new PriorityQueue<ListNode>(Collections.reverseOrder());
//        Queue<Pair> dq = new ArrayDeque();
//        int minVal=0, maxVal=0;
//
//        dq.add(new Pair(A, 0));
//
//        while(dq.size()>0){
//            Pair rp = dq.remove();
//
//            minVal = Math.min(minVal, rp.val);
//            maxVal = Math.max(maxVal, rp.val);
//
//            //map.put(rp.val, map.getOrDefault(rp.val, new ArrayList<>())); //Insert rp.node.val in the map against rp.val
//
//            if(map.containsKey(rp.val)){
//                ArrayList<Integer> list = map.get(rp.val);
//                list.add(rp.node.val);
//                map.put(rp.val, list);
//            }else{
//                ArrayList<Integer> list = new ArrayList<>();
//                list.add(rp.node.val);
//                map.put(rp.val, list);
//            }
//
//
//
//            if(rp.node.left != null){
//                dq.add(new Pair(rp.node.left, rp.val-1));
//            }
//
//            if(rp.node.right != null){
//                dq.add(new Pair(rp.node.right, rp.val+1));
//            }
//        }
//
//        for(int i=minVal; i<=maxVal; i++){
//            ans.add(map.get(i));
//        }
//
//        return ans;
//
//    }
//}
//
///**
// * Definition for binary tree
// * class TreeNode {
// *     int val;
// *     TreeNode left;
// *     TreeNode right;
// *     TreeNode(int x) {
// *      val = x;
// *      left=null;
// *      right=null;
// *     }
// * }
// */
//
//class Pair{
//    TreeNode node;
//    int val;
//
//    Pair(TreeNode node, int value){
//        this.node = node;
//        this.val = value;
//    }
//
//}
//
