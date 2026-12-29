class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a,b) -> Integer.compare(b[1],a[1]));
        int totalunits=0;
        for(int i=0;i<boxTypes.length;i++){
            int boxAv=boxTypes[i][0];
            int units=boxTypes[i][1];
            int loadBoxes=Math.min(boxAv,truckSize);

            totalunits +=loadBoxes * units;
            truckSize -=loadBoxes;
            if(truckSize ==0)
            break;
        }
         return totalunits;
    }
}