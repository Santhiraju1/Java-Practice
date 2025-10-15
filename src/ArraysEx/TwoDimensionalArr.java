 package ArraysEx;

// import java.util.Scanner;
public class TwoDimensionalArr{
  // Program to demonstrate 2-D jagged array in Java
    public static void main(String[] args) {
        int m = 10;
        int arr[][]=new int[m][];
        for(int i=0;i<arr.length;i++){
            arr[i]=new int[i+1];
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=i;
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
       
       
    }
}


