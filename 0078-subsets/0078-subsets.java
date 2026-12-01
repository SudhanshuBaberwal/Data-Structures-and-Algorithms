class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        int total = 1 << n;
        for (int mask = 0; mask < total ; mask++) {
            List<Integer> list = new ArrayList<>();
            for (int i=0;i<n;i++){
                if ((mask & (1 << i)) != 0) {
                    list.add(nums[i]);
                }
            }
            result.add(new ArrayList<>(list));
        }
        return result;
    }
}