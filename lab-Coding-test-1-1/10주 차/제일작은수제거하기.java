class Solution {
    public int[] solution(int[] arr) {
        if(arr.length == 1) {
            int[] answer = {-1};
            return answer;
        }
        int answer[] = new int[arr.length - 1];
        int mini = 0;
        
        for(int i= 0; i < arr.length; i++){
            if(arr[mini] > arr[i]) mini = i;
        }
        
        for(int i = mini + 1; i < arr.length; i++) {
            arr[i - 1] = arr[i];
        }
        
        for(int i = 0; i < arr.length - 1; i++) {
            answer[i] = arr[i];
        }
        return answer;
    }
}
//문제링크 : https://school.programmers.co.kr/learn/courses/30/lessons/12935
