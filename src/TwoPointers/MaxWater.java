public class MaxWater {
    public static void main(String[] args){
        int[] height={1,8,6,2,5,4,8,3,7};
        int maxArea=Integer.MIN_VALUE;
        for(int i=0;i<height.length;i++){
            for(int j=i+1;j<height.length;j++){
                int width=j-i;
                int h=Math.min(height[i],height[j]);
                int current_area= width*h;
                if(maxArea<current_area){
                    maxArea=current_area;
                }
            }
        }
        System.out.println("The maxinum area of the container is :"+maxArea);
    }
}
