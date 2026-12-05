class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> answer = new ArrayList<>();
        traverse(root, 0, answer);
        return answer;
    }

    private void traverse(TreeNode node, int level, List<List<Integer>> answer) {
        if (node == null) {
            return;
        }
        if (answer.size() == level) {
            answer.add(new ArrayList<>());
        }
        answer.get(level).add(node.val);
        traverse(node.left, level + 1, answer);
        traverse(node.right, level + 1, answer);
    }
}
