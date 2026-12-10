class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        //loop each triplet
        int[] res = null;
        for (int[] triplet :  triplets) {
            //check  3 nums with  the target
            if (!checkTrip(triplet,  target)) continue;
           
            if (res == null) res = triplet;
            else {
            res = getMax(res, triplet);
            }
            
            //if target match return
            if (Arrays.equals(res, target)) {
                //System.out.println("here: " );
                return true;
            }
            }
           return false;
        }
        

        
    

    int[] getMax(int[] res, int[] triplet){
        int[] re = new int[3];
        System.out.println("trip: " + Arrays.toString(triplet));
        int k = 0;
        for (int i = 0; i < 3 ;i++) {
            re[k++] = Math.max(res[i], triplet[i]);
        }
        System.out.println("re: " + Arrays.toString(re));
        return re;
    }

    boolean checkTrip(int[] triplet, int[] target){
       
        for (int i = 0; i < 3 ;i++) {
            if (triplet[i] > target[i]) return false;
        }
       
        return true;
    }
}
