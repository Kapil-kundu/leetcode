class Solution {

    public void allSubset(int[] nums, List<List<Integer>> output, List<Integer> ans, int i) {

        if(i == nums.length) {
            output.add(new ArrayList<>(ans));
            return;
        }

        //include element

        ans.add(nums[i]);
        allSubset(nums, output, ans, i + 1);


        //exclude element
        ans.remove(ans.size() - 1);
        allSubset(nums, output, ans, i + 1);

    }

    public List<List<Integer>> subsets(int[] nums) {
        

        List<List<Integer>> output = new ArrayList<>();

        List<Integer> ans = new ArrayList<>();

        allSubset(nums, output, ans, 0);
        return output;
    }
}

