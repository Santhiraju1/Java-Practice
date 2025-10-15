package ArraysEx;

import java.util.Arrays;
import java.util.Random;

public class DescendingSort {
    public static void main(String[] args) {
        int[] fA=getDescending(10);
        System.out.println(Arrays.toString(fA));
        int[] newCops=Arrays.copyOf(fA,fA.length);
        System.out.println("new copy of fA"+Arrays.toString(newCops));
        Arrays.sort(fA);
        System.out.println(Arrays.toString(fA));
        int start=0;
        int end= fA.length-1;
        int temp=0;
        while(start<end){
            temp=fA[start];
            fA[start]=fA[end];
            fA[end]=temp;
            start++;
            end--;
        }
        System.out.println(Arrays.toString(fA));
        System.out.println("new copy of fA after "+Arrays.toString(newCops));
    }

    public static int[] getDescending(int len){
        Random re=new Random();
        int[] firstArray=new int[len];
        for(int i=0;i<len;i++){
            firstArray[i]=re.nextInt(10);
        }
        return firstArray;
    }
}
