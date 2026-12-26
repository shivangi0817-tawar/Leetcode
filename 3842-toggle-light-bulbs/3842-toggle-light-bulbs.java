class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> b) {
        int[] cnt = new int[101];
        for (int x : b) cnt[x]++;
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if ((cnt[i] & 1) == 1) ans.add(i);
        }
        return ans;
    }
}