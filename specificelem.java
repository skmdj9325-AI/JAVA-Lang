// finding specific element 

public class specificelem{
    public static void main(String[] args) {
        int arr[]= {1,2,3,4,5};
        int key = 4;
        boolean found = false;
        for(int i: arr)
            if (i == key){
                found = true;
            }
            System.out.println("Found:" +found);
        
    }
    }
