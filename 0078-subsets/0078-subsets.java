class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {

        List<Integer> curr = new ArrayList<>();

        backtrack(0, nums, curr);

        return ans;
    }

    public void backtrack(int start, int[] nums, List<Integer> curr) {

        ans.add(new ArrayList<>(curr));

        for (int i = start; i < nums.length; i++) {

            curr.add(nums[i]);

            backtrack(i + 1, nums, curr);

            curr.remove(curr.size() - 1);
        }
    }
}