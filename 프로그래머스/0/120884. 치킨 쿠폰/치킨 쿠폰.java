class Solution {
    public int solution(int chicken) {
        int answer = 0;
        int remainder = 0;
        
        while(chicken >= 10){
            remainder += chicken % 10;
            chicken = chicken / 10;
            answer += chicken;
        }
        if(chicken < 10){
            remainder += chicken;
        }
        while(remainder >=10){
            int freeChicken = remainder / 10;
            answer += freeChicken;
            remainder = remainder % 10 + freeChicken;
        }
        
        return answer;
    }
}