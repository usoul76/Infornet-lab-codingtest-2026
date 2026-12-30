class Solution {
    public int solution(int[][] sizes) {
        int maxWidth = 0;
        int maxHeight = 0;

        for (int[] card : sizes) {
            int longSide = Math.max(card[0], card[1]);
            int shortSide = Math.min(card[0], card[1]);

            maxWidth = Math.max(maxWidth, longSide);
            maxHeight = Math.max(maxHeight, shortSide);
        }

        return maxWidth * maxHeight;
    }
}
//문제링크 : https://school.programmers.co.kr/learn/courses/30/lessons/86491
