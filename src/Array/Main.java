package Array;

public class Main {
    public static void main(String[] args) {

        Arrayss arr1=new Arrayss();
        int []a= {1,2,3,4,5,6,7};
        Arrayss.Travelsal(a);
        int search_result=arr1.linearSearch(a,2);

        if(search_result != -1)
            System.out.println("Value found at index: "+search_result);
        else
            System.out.println("Value not found !");


    }
}
