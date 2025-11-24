package com.binarytree;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        BinaryTreeOperations operations = new BinaryTreeOperations();
        
        // Создаем тестовое дерево
        //       1
        //      / \
        //     2   3
        //    / \   \
        //   4   5   6
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);
        
        System.out.println("=== БИНАРНЫЕ ДЕРЕВЬЯ НА JAVA ===");
        
        // 1. Подсчет листьев
        System.out.println("1. Количество листьев: " + operations.countLeaves(root));
        
        // 2. Глубина дерева
        System.out.println("2. Глубина дерева: " + operations.treeDepth(root));
        
        // 3. Проверка BST
        System.out.println("3. Является ли BST: " + operations.isBST(root));
        
        // 4. Сумма по уровням
        System.out.println("4. Суммы по уровням: " + operations.levelSum(root));
        
        // 5. Проверка симметрии
        System.out.println("5. Симметрично ли: " + operations.isSymmetric(root));
        
        // 6. Наименьший общий предок
        TreeNode p = root.left.left; // узел 4
        TreeNode q = root.left.right; // узел 5
        TreeNode lca = operations.lowestCommonAncestor(root, p, q);
        System.out.println("6. LCA(4, 5): " + (lca != null ? lca.val : "null"));
        
        // 7. Размеры поддеревьев
        System.out.println("7. Размеры поддеревьев:");
        Map<TreeNode, Integer> sizes = operations.subtreeSizes(root);
        for (Map.Entry<TreeNode, Integer> entry : sizes.entrySet()) {
            System.out.println("   Узел " + entry.getKey().val + ": размер = " + entry.getValue());
        }
        
        System.out.println("=== ТЕСТИРОВАНИЕ ЗАВЕРШЕНО ===");
    }
}
