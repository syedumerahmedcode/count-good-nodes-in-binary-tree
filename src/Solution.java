public class Solution {
    public int goodNodes(TreeNode root) {
        return countGoodNodes(root, Integer.MIN_VALUE);

    }

    private int countGoodNodes(TreeNode node, int maxSoFar) {
        /**
         * If the node is a leaf node
         */
        if (node == null) {
            return 0;
        }
        int count = 0;
        /**
         * Check if the current node is a good node
         */
        if (node.val >= maxSoFar) {
            /**
             * current node is a good node so update the maximum value along this path
             */
            count = 1;
            maxSoFar = node.val;
        }
        /**
         * Count good nodes in left and right sub trees retursively
         */
        count += countGoodNodes(node.left, maxSoFar);
        count += countGoodNodes(node.right, maxSoFar);
        
        return count;
    }

}
