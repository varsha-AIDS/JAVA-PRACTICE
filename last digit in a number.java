class Solution {
    public int getLastDigit(String a, String b) {
        // code here
        int cyclelength;



        int lastDigit=a.charAt(a.length()-1)- '0';

        boolean isZero = true;

        for (int i=0;i<b.length();i++){
            if(b.charAt(i)!= '0'){
                isZero = false;
                break;
            }
        }

        if (isZero){
            return 1;
        }



        if(lastDigit==0||lastDigit==1||lastDigit==6||lastDigit==5){
            cyclelength = 1;
        }

        else if(lastDigit==4||lastDigit==9){
            cyclelength = 2;
        }

        else{
            cyclelength = 4;
        }


        int rem = 0;
        for (int i = 0;i < b.length(); i++){
            int digit = b.charAt(i) - '0';
            rem = (rem * 10 + digit)%cyclelength;
        }

        if(rem==0){
            rem = cyclelength;
        }

        int answer = 1;

        for (int i = 0;i < rem; i++){
            answer = (answer * lastDigit ) % 10;
        }

        return answer;
    }
}


