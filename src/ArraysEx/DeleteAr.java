package ArraysEx;

public class DeleteAr {
    public static void deleteAr(char[] ar,int pos){
        for(int i=pos-1;i<ar.length-1;i++){
            ar[i]=ar[i+1];
        }
        ar[(ar.length)-1]='0';

    }

    public static void main(String[] args) {
        char[] arr=new char[4];
        arr[0]='a';
        arr[1]='b';
        arr[2]='c';
        arr[3]='d';
        DeleteAr.deleteAr(arr,2);
        for(char ab:arr){
            System.out.println(ab);
        }
    }
}
