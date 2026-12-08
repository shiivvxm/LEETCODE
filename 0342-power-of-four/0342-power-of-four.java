class Solution {
    boolean isPowerof2(long n){
        return ((n & (n-1))== 0 );
    }
    boolean isSq(long n ){
         long root = (long)(Math.sqrt(n));
         return( root*root == n);
    }
     public boolean isPowerOfFour(int n) {
        if(n == 0) return false;
        return isPowerof2(n) && isSq(n);
    }
}