class Solution {
    public int[] solution(int[][] score) {
        int[] answer = new int[score.length];
        int[] rank = new int[score.length];
        
        for(int i=0; i<score.length; i++){
            rank[i] = (score[i][0] + score[i][1]);
        } // [150], [140], [110], [120]
        
        for(int i=0; i<score.length; i++){//0, 1, 2, 3
            answer[i] = 1; // [1], [1], [1], [1]
            for(int j=0; j<score.length; j++){ //0, 1, 2, 3
                if(rank[j] > rank[i])
                    answer[i]++;
            }
        }
        
        return answer;
    }
}