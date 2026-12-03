import java.util.Scanner;

public class SumOf2Darray{
    public static void main(String[] args){
        int sum=0;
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

        System.out.println("The Sum of 2D Array: ");
        for(int k=0;k<arr.length;k++){
            for(int l=0;l<arr[k].length;l++){
                sum+=arr[k][l];
            }
        }
    }
}
