class Solution {
    public boolean armstrongNumber(int n) {
        // code here
        if(n<0){
            return false;
        }

        if(n==0){
            return true;
        }

        int original = n;

        //count the total no of digits

        int digits = 0;

        int temp = n;
        while(temp > 0){

            digits++;
            temp = temp/10;
        }

        //to compute the sum

        int sum = 0;
        temp =n;

        while(temp>0){

            int base = temp%10;

            sum+=(int)Math.pow(base,digits);
            temp/=10;
        }

        return sum==original;



    }
}