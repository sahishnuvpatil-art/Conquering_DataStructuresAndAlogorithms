class Solution {
    public boolean isPowerOfFour(int n) {
        if(n<=0)return false;
        return sa(n);
    }

    public boolean sa(int n) {
        if(n==1)return true;
        else if(n%4!=0)return false;
        return sa(n/4);
    }
}