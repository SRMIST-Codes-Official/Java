class Solution {
    public int minDeletion(String s, int k) {
        int[] arr=new int[26];
        int cnt=0;
        for(char c: s.toCharArray()){
            arr[c-'a']++;
        }
        Arrays.sort(arr);
        for(int i=25-k;i>=0;i--){
            cnt+=arr[i];
        }
        return cnt;
    }
}