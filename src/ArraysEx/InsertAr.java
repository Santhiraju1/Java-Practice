package ArraysEx;

public class InsertAr {
    public static void insert(char[] ar,int pos,char val){
        for(int i=ar.length-1;i>=pos;i--){
            ar[i]=ar[i-1];
        }
        ar[pos-1]=val;
    }

    public static void main(String[] args) {
        char[] arr={'A','B','C','D','E'};
        InsertAr.insert(arr,2,'s');
        for(char a:arr){
            System.out.println(a);
        }



    }

}
