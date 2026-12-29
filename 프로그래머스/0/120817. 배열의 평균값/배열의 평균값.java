class Solution {
    public double solution(int[] numbers) {
        int total = 0;
        for(int number : numbers){
            total += number;
        }
        return (double)total / numbers.length;
    }
}