import java.util.Scanner;

public class PrintMatrix {
    public static void main(String[] args){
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

        System.out.println("The 2D array in the form of MATRIX: ");
        for(int k=0;k<arr.length;k++){
            for(int l=0;l<arr[k].length;l++){
                System.out.print(arr[k][l]+" ");
            }
            System.out.println("");
        }

    }
}
