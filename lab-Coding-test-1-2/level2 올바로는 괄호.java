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
//코드 짠 이유 : 1학년 전공인 컴퓨터활용 학점이 A0가 나와서 짰다.
