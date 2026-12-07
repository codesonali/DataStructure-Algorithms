class Solution 
{
    int pIdx;

    public TreeNode buildTree(int[] inorder, int[] postorder) 
    {
        pIdx = postorder.length - 1;

        return helper(postorder, inorder, 0, inorder.length - 1);
    }

    private TreeNode helper(int[] postorder, int[] inorder,
                            int left, int right)
    {
        if(left > right)
            return null;

        // 1. Create root
        TreeNode root = new TreeNode(postorder[pIdx--]);

        // 2. Find root in inorder
        int inIdx = search(inorder, left, right, root.val);

        // 3. Build RIGHT subtree first
        root.right = helper(postorder, inorder, inIdx + 1, right);

        // 4. Build LEFT subtree
        root.left = helper(postorder, inorder, left, inIdx - 1);

        return root;
    }

    private int search(int[] inorder, int left, int right, int val)
    {
        for(int i = left; i <= right; i++)
        {
            if(inorder[i] == val)
                return i;
        }

        return -1;
    }
}