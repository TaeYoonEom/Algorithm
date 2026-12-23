class Solution {
    public int solution(String A, String B) {
        String current = A;

        for (int count = 0; count < A.length(); count++) {
            if (current.equals(B)) {
                return count;
            }

            int lastIndex = current.length() -1;
            current = current.charAt(lastIndex) + current.substring(0, lastIndex);
        }

        return -1;
    }
}