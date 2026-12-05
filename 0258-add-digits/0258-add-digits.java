class Solution {
    public int addDigits(int num) {
        while(num >= 10){
            int sum = 0;
            while(num > 0){
                sum += num % 10;        // gets last digit
                num /= 10;               // removes last digit
            }

            num = sum;
        }
        return num;
    }
}