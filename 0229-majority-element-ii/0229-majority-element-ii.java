class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> l = new HashMap<>();
        int c = n / 3;
        for (int num : nums) {
            l.put(num, l.getOrDefault(num, 0) + 1);
        }
        List<Integer> h = new ArrayList<>();
        for (int k : l.keySet()) {
            if (l.get(k) > c) {
                h.add(k);
            }
        }
        return h;
    }
}