import java.util.Arrays;
public class sortarray{
    public static void main(String[] args) {
        int[]arr= {12,11,32,13,56};
        int sort;
        Arrays.sort(arr);
        for(int i: arr)
        System.out.print(i+" ");
    }
}