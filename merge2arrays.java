public class merge2arrays{
    public static void main(String[] args) {
        int[] arr1= {1,2,3,4,5};
        int[] arr2= {6,7,8,9, 10};
        int[] arr3= new int[arr1.length + arr2.length];

        int i = 0;
        for(int x: arr1) arr3[i++] = x;
        for(int x: arr3) arr3[i++] = x;
        for(int x: arr3)
        System.out.print(x+" ");
             
        }
    }
