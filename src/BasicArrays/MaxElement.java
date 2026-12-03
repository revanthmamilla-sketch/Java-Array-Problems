import java.util.Scanner;

public class MaxElement{
    public static void main(String[] args){
        int max=Integer.MIN_VALUE;
        System.out.println(max);
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the No of rows: ");
        int i=sc.nextInt();
        System.out.println("Enter the No of colums: ");
        int j=sc.nextInt();

        int[][] arr=new int[i][j];
        System.out.println("Enter the Elements of array:");
        for(int k=0;k<arr.length;k++){
            for(int l=0;l<arr[k].length;l++){
                arr[k][l]=sc.nextInt();
            }
        }
        for(int k=0;k<arr.length;k++){
            for(int l=0;l<arr[k].length;l++){
                if(max<arr[k][l]){
                    max=arr[k][l];
                }
            }
            System.out.println(" the maximum number in this row  is :"+max);

        }
        System.out.println(" the maximum number in the array is :"+max);

    }
}
