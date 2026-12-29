class Solution {
    boolean solution(String s) {
        boolean answer = false;
        int count = 0;
        for(int i = 0; i<s.length();i++){
            if(s.charAt(i) == '('){
                count++;
            }if(s.charAt(i) == ')'){
                count--;
            }if(count < 0){
                break;
            }
        }if(count == 0){
            answer = true;
        }
        return answer;
    }
}
//문제링크 : https://school.programmers.co.kr/learn/courses/30/lessons/12909?language=java
//전공 A0이하여서 푼 문제
