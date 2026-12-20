class Solution {
    public int solution(int n) {
        int number = 0; 
        int passedCount = 0;
        
        while(passedCount < n){
            number++;
            
            if(number % 3 != 0 && 
               !String.valueOf(number).contains("3")) {
                passedCount++;
            }
        }
        return number;
    }
}