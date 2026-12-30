class Solution {
    public int solution(int[] absolutes, boolean[] signs) {
        int answer = 0;
        for(int i = 0; i < absolutes.length; i++){
            answer += signs[i] ? absolutes[i] : absolutes[i] * -1;
        }
        return answer;
    }
}
//문제링크 : https://school.programmers.co.kr/learn/courses/30/lessons/76501
