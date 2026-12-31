class Solution {
    public double solution(int[] arr) {
        double answer; 
        int tatal = 0;
        for (int i : arr){
            tatal+= i;
        }
        answer = (double)tatal / arr.length;
        return answer;
    }
}