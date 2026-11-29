class Solution {
    public double myPow(double x, int n) {
        if(n==0){
            return 1;
        }else if(n==1){
            return x;
        }else if(n==-1){
            return 1/x;
        }else if(n%2==0){
            double val = myPow(x,n/2);
            return val*val;
        }else{
            return x*myPow(x,n-1);
        }
    }
}
