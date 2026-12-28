class Solution {

    public int minLights(int[] lights) {

        int[] diff = new int[lights.length];

        for (int i = 0; i < lights.length; i++) {

            if (lights[i] > 0) {
                int val = lights[i];
                lights[i] = 0;
                  int start = Math.max(0, i - val);
        int end = Math.min(lights.length - 1, i + val);

        diff[start]++;
       if(end + 1 < lights.length) diff[end+1]--;

            }
        }
        
        for(int i = 1;i<lights.length;i++){
            diff[i] = diff[i] + diff[i-1];
        }

        int i = 0;
        int j = 0;
        int bulb = 0;
        while (j < diff.length) {
            i = j;
            if (diff[j] == 0) {
                while (j < diff.length && diff[j] == 0) {
                    j++;
                }
                int val = j - i;
                bulb += (val + 3 - 1) / 3;
            } else {
                j++;
            }

        }

        return bulb;
    }
}