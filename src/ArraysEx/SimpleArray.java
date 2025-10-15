package ArraysEx;

import java.util.Arrays;
import java.util.Random;


public class SimpleArray {
    public static void main(String[] args) {
        int[] arr = new int[5];
        arr[1]=5;
        System.out.println("first array = "+arr[1]);
        System.out.println("length of array = "+arr.length);
        System.out.println(Arrays.toString(arr));
        int[] firstArray=getRandomArray(7);
        System.out.println(Arrays.toString(firstArray));
        Arrays.sort(firstArray);
        System.out.println(Arrays.toString(firstArray));

        int[] secondArray=new int[7];
        System.out.println("secondArray : "+Arrays.toString(secondArray));
        Arrays.fill(secondArray,5);
        System.out.println("fill with 5: "+Arrays.toString(secondArray));

        int[] thirdArray=getRandomArray(10);
        System.out.println(Arrays.toString(thirdArray));
        System.out.println("============================>>");
        int[] fourthArray= Arrays.copyOf(thirdArray
        ,thirdArray.length);
        System.out.println(Arrays.toString(fourthArray));

        Arrays.sort(fourthArray);
        System.out.println("sort 3 "+Arrays.toString(thirdArray));
        System.out.println("sort 4 "+Arrays.toString(fourthArray));

        int[] smallArray=Arrays.copyOf(thirdArray,5);
        System.out.println("copy 3 with 5 values "+Arrays.toString(smallArray));

        int[] largeArray=Arrays.copyOf(thirdArray,15);
        System.out.println(Arrays.toString(largeArray));

        String[] strArray=new String[]{"raju","ram","raj","ali"};

        Arrays.sort(strArray);
        System.out.println(Arrays.toString(strArray));
        if(Arrays.binarySearch(strArray,"ram")>=0){
            System.out.println("given key word found in strArray");
        }else{
            System.out.println("given key is not found");
        }
        int[] s1={1,2,3,4,5};
        int[] s2={1,2,3,4,5};
        if(Arrays.equals(s1,s2)){
            System.out.println("s1 and s2 are equal");
        }else{
            System.out.println("s1 and s2 are not equal");
        }
    }
    public static int[] getRandomArray(int len){
        Random re=new Random();
        int[] newInt= new int[len];
        for(int i=0;i<len;i++){
            newInt[i]=re.nextInt(100);
        }
        return newInt;
    }
}
