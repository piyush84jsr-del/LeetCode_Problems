
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {

        ArrayList<Integer> m = new ArrayList<>();

        Arrays.sort(nums);

        int k = 1;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == k) {
                k++;
            }
            else if (nums[i] > k) {
                m.add(k);
                k++;
                i--;
            }
        }

        while (k <= nums.length) {
            m.add(k);
            k++;
        }

        return m;
    }
}
