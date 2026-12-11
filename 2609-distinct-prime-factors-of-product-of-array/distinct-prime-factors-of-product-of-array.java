class Solution {
    public int distinctPrimeFactors(int[] nums) {
        TreeSet<Integer> tree= new TreeSet<>();
        for(int a:nums){
            for(int i=2;i<=a;i++){
                while(a%i==0){
                    tree.add(i);
                    a=a/i;
                }
            }
        }
        return tree.size();
    }
}