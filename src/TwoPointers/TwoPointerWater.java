public class TwoPointerWater {
    public static void main(String[] args){
        int[] height={1,8,6,2,5,4,8,3,7};
        int lp=0,rp=height.length-1;
        int MaxArea=Integer.MIN_VALUE;
        while(lp<rp){
            int width=rp-lp;
            int h=Math.min(height[lp],height[rp]);
            int currentArea=width*h;
            if(currentArea>MaxArea){
                MaxArea=currentArea;
            }
            if(height[rp]<height[lp]){
                rp--;
            }
            else {
                lp++;
            }
        }
        System.out.println("The maxinum area of the container is :"+MaxArea);

    }
}
