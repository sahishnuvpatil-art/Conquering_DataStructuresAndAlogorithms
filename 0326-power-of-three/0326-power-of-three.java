class Solution {
    public boolean isPowerOfThree(int n) {
        if(n<=0)return false;
        return sa(n);
    }

    public boolean sa(int n) {
        if(n==1)return true;
        else if(n%3!=0)return false;
        return sa(n/3);
    }
}