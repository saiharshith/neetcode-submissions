class Solution {
    public int[] plusOne(int[] digits) {
        int sum,carry=0;
        for(int i=digits.length-1;i>=0;i--){
            if(digits[i]==9){
                digits[i]=0;
                carry=1;
            }else{
                digits[i]++;
                carry=0;
                break;
            }
        }

        if(carry==0){
            return digits;
        }

        int[] ans = new int[digits.length+1];
        ans[0]=1;

        return ans;
    }
}
