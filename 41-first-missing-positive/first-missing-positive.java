class Solution {
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> set= new HashSet<>();
        for(int x:nums){
            set.add(x);
        }
        int a=1;
        while(set.contains(a)){
            a++;
        }
        return a;
    }
}