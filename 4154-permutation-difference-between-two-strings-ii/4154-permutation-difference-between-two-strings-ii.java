class Solution {
    public long findPermutationDifference(String s, String t) {
        List<Integer>[] pos = new ArrayList[26];
        for(int i=0;i<26;i++){
            pos[i]=new ArrayList<>();
        }
        for(int i=0;i<s.length();i++){
            pos[s.charAt(i)-'a'].add(i);
        }
        long ans = 0;
        int[] count = new int[26];
        for(int j=0;j<t.length();j++){
            int ch = t.charAt(j)-'a';
            int i = pos[ch].get(count[ch]);
            ans+=Math.abs(i-j);
            count[ch]++;
        }
        return ans;
    }
}