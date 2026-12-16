import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<TreeNode> generateTrees(int n) {
        if (n <= 0) {
            return new ArrayList<>();
        }
        return build(1, n);
    }

    private List<TreeNode> build(int a, int b) {
        List<TreeNode> res = new ArrayList<>();

        if (a > b) {
            res.add(null);
            return res;
        }

        for (int r = a; r <= b; r++) {
            List<TreeNode> leftList = build(a, r - 1);
            List<TreeNode> rightList = build(r + 1, b);

            for (TreeNode l : leftList) {
                for (TreeNode rNode : rightList) {
                    TreeNode root = new TreeNode(r);
                    root.left = l;
                    root.right = rNode;
                    res.add(root);
                }
            }
        }

        return res;
    }
}