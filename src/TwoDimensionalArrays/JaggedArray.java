import java.util.Scanner;

public class JaggedArray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[][] arr=new int[3][];
        arr[0]=new int[2];
        arr[1]=new int[1];
        arr[2]=new int[3];
        System.out.println("Enter the elements of array :");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter the elements of array :");
        for(int i=0;i<arr.length;i++){
            int count=0,sum=0;
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] +" ");
                count++;
                sum+=arr[i][j];
            }
            System.out.println("");
            System.out.println("No of elements in "+ (1+i) +"row is "+ count);
            System.out.println("The sum of elements in "+ (1+i) +"row is "+sum);
        }

    }
}
