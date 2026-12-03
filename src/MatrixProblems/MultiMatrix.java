import java.util.Scanner;

public class MultiMatrix {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the rows nd column of Matrix2");
        System.out.println("Enter the No of rows in Matrix1: ");
        int rows1=sc.nextInt();
        System.out.println("Enter the No of colums in Matrix1: ");
        int column1=sc.nextInt();
        int[][] Matrix1=new int[rows1][column1];

        System.out.println("Enter the rows nd column of Matrix2");
        System.out.println("Enter the No of rows in Matrix2: ");
        int rows2=sc.nextInt();
        System.out.println("Enter the No of colums in Matrix2: ");
        int column2=sc.nextInt();
        System.out.println("Enter the Elements of array:");
        int[][] Matrix2=new int[rows2][column2];
        int[][] multi=new int[rows1][column2];
        if(column1!=rows2){
            System.out.println("No.of column in first matrix is Not Equal to No rows in second matrix");

        }
        else {
            for (int i = 0; i < rows1; i++) {
                for (int j = 0; j < column1; j++) {
                    int sum = 0;
                    for (int k = 0; k < column1; k++) {
                        sum = sum + Matrix1[i][k] * Matrix2[k][j];
                        multi[i][j] = sum;
                    }
                }
            }
        }
        System.out.println("The multiplication matrix is:");
        for(int i=0;i<rows1;i++){
            for(int j=0;j<column2;j++){
                System.out.print(multi[i][j]+" ");
            }
            System.out.println("");
        }
    }
}
