class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int l = hand.length;
        if (l%groupSize != 0) return false;
        int ngps = l/groupSize;

        Arrays.sort(hand);
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : hand) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int i = 0; i < l; i++) {
            int st = hand[i];
            if (map.get(st) > 0) {
                for (int j = st; j  < st +  groupSize; j++) {
                    if (map.getOrDefault(j, 0) == 0) return false;
                    int count = map.get(j);
                    map.put(j, count-1 );
                }
            }
        }
        return true;
    }
}
