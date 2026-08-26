class Solution {
    public boolean isPalindrome(int x) {
        int y=x;
         int result=0;
         while(x>0){
        int  lastdigit=x%10;
         result=result*10+lastdigit;
         x=x/10;
         }
        if (y==result){
       return true;
        }
        else{
           return false;
        }
    }
}