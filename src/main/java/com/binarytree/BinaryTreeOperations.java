package com.binarytree;

import java.util.*;

public class BinaryTreeOperations {
    
    // 1. Подсчет количества листьев
    public int countLeaves(TreeNode root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 1;
        return countLeaves(root.left) + countLeaves(root.right);
    }
    
    // 2. Нахождение глубины дерева
    public int treeDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(treeDepth(root.left), treeDepth(root.right));
    }
    
    // 3. Проверка является ли дерево BST
    public boolean isBST(TreeNode root) {
        return isBSTHelper(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    
    private boolean isBSTHelper(TreeNode node, long minVal, long maxVal) {
        if (node == null) return true;
        if (node.val <= minVal || node.val >= maxVal) return false;
        return isBSTHelper(node.left, minVal, node.val) && 
               isBSTHelper(node.right, node.val, maxVal);
    }
    
    // 4. Сумма значений на каждом уровне
    public List<Integer> levelSum(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            int levelSum = 0;
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                levelSum += node.val;
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(levelSum);
        }
        return result;
    }
    
    // 5. Проверка симметрии
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        return isMirror(root.left, root.right);
    }
    
    private boolean isMirror(TreeNode left, TreeNode right) {
        if (left == null && right == null) return true;
        if (left == null || right == null) return false;
        return (left.val == right.val) && 
               isMirror(left.left, right.right) && 
               isMirror(left.right, right.left);
    }
    
    // 6. Наименьший общий предок
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;
        
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        
        if (left != null && right != null) return root;
        return left != null ? left : right;
    }
    
    // 7. Размеры поддеревьев
    public Map<TreeNode, Integer> subtreeSizes(TreeNode root) {
        Map<TreeNode, Integer> sizes = new HashMap<>();
        calculateSubtreeSizes(root, sizes);
        return sizes;
    }
    
    private int calculateSubtreeSizes(TreeNode node, Map<TreeNode, Integer> sizes) {
        if (node == null) return 0;
        
        int leftSize = calculateSubtreeSizes(node.left, sizes);
        int rightSize = calculateSubtreeSizes(node.right, sizes);
        int totalSize = 1 + leftSize + rightSize;
        
        sizes.put(node, totalSize);
        return totalSize;
    }
}
