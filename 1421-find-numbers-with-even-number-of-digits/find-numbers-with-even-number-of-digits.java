class Solution {
    public int findNumbers(int[] nums) {

        int totaleven =0;

        for(int num : nums){
            int digit =0;
            while(num > 0){
                num = num/10;
                digit ++;
            }
            if(digit % 2 == 0){
                totaleven++;
            }
        }
    return totaleven;}
}