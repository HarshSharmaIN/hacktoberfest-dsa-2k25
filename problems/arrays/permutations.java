import java.util.ArrayList;
import java.util.List;

class Solution {

    // Main function to generate permutations
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        recurPermute(0, nums, ans); // Start recursion from index 0
        return ans;
    }

    // Recursive helper function
    private void recurPermute(int idx, int[] nums, List<List<Integer>> ans) {
        // Base case: if index reaches the length, add current permutation to answer
        if (idx == nums.length) {
            List<Integer> ds = new ArrayList<>();
            for (int num : nums) {
                ds.add(num);
            }
            ans.add(new ArrayList<>(ds));
            return;
        }

        // Swap each element with the current index and recurse
        for (int i = idx; i < nums.length; i++) {
            swap(i, idx, nums);            // Swap to create a new permutation
            recurPermute(idx + 1, nums, ans); // Recurse for next index
            swap(i, idx, nums);            // Backtrack to previous state
        }
    }

    // Swap helper function
    private void swap(int i, int j, int[] nums) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
