class Solution {
    static boolean isPrime(int n) {
        // code here

        if(n<=1){
            return false;
        }

        if(n==2){
            return true;
        }


        if(n%2==0){
            return false;
        }

        int i =3;
        while(i*i<=n){
            if(n%i==0){
                return false;
            }

            i+=2;
        }

        return true;
    }
}