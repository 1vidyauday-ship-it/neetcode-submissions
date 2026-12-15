class Solution {
    public int[] plusOne(int[] digits) {
        int carry = 0;
        List<Integer> list = new ArrayList<>();
        for (int i = digits.length-1; i >= 0; i--) {
            int n = digits[i];
            int sum = n + carry;
            if (i == digits.length-1 ) sum = sum +1;
            if (sum > 9) {
                carry = 1;
                list.add(sum%10);
            } else {
                carry = 0;
                list.add(sum);

            }
        }
        if (carry == 1) list.add(carry);
        Collections.reverse(list);
        //System.out.println(list);
        int[] ret = list.stream().mapToInt(Integer::intValue).toArray();
        return ret;
    }
}
