/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null){
            return true;
        }
        if(p==null || q==null){
            return false;
        }
        if(p.val != q.val){
            return false;
        }

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}



// class Solution {
//     public boolean isSameTree(TreeNode p, TreeNode q) {
//         List<Integer> pVal = new ArrayList<>();
//         List<Integer> qVal = new ArrayList<>();
//         pCheck(p, pVal);
//         qCheck(q, qVal);
//         System.out.println(pVal);
//         System.out.println(qVal);
//         return pVal == qVal;
//     }
//     private static void pCheck(TreeNode p, List<Integer> pVal){
//         if(p == null){
//             return;
//         }
//         pVal.add(p.val);
//         pCheck(p.left, pVal);
//         pCheck(p.right, pVal);
//     }
//     private static void qCheck(TreeNode q, List<Integer> qVal){
//         if(q == null){
//             return;
//         }
//         qVal.add(q.val);
//         qCheck(q.left, qVal);
//         qCheck(q.right, qVal);
//     }
// }