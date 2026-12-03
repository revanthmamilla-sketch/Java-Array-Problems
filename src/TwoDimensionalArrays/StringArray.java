import java.util.Scanner;

public class StringArray {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        String[][] arr= new String[3][];
        arr[0]=new String[4];
        arr[1]=new String[2];
        arr[2]=new String[3];
        System.out.println("Enter the Elements in String Array:");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=sc.nextLine();
            }
        }
        System.out.println("The Elements in String Array is :");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println(" ");
        }

    }
}
