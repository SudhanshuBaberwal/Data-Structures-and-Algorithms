class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int i = 0;
        int j = n-1;
        int area = -1;
        while (i < j){
            int l = height[i];
            int r = height[j];
            int w = j-i;
            int h = Math.min(l,r);
            area = Math.max(area,w*h);
            if (l < r){
                i++;
            }
            else{
                j--;
            }
        }
        return area;
    }
}