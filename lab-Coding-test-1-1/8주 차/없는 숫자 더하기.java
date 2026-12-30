class Solution {
    public int solution(int[] numbers) {
        int sum = 45;
        for (int i : numbers) {
            sum -= i;
        }
        return sum;
    }
}
//문제링크 : https://school.programmers.co.kr/learn/courses/30/lessons/86051
