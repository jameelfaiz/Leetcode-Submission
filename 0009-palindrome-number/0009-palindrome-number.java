class Solution {
    public boolean isPalindrome(int x) {
        int og=x;
        int rev=0;
        if(x<0){
            return false;
        }
        while(x!=0){
            int rem=x%10;
            rev=(rev*10)+rem;
            x/=10;
        }
            return rev==og;
}

}