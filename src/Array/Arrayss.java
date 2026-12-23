package Array;

import java.util.Scanner;

public class Arrayss {

    public void reverseTravelsal(int []numbers){
        for (int i=numbers.length-1;i>=0;i--)
            System.out.println("Index["+i+"]="+numbers[i]);
    }

    public static void Travelsal(int []numbers){
        for (int i=0;i<numbers.length;i++)
            System.out.println("Index["+i+"]="+numbers[i]);
    }
    public static void input(int []array){
        Scanner in = new Scanner(System.in);

        for (int i=0; i<array.length; i++) {
            System.out.println("Enter number:");
            array[i] = in.nextInt();
        }
    }
    public void update(int []a,int index,int nvalue){
        if(index<0 || index>=a.length)
            System.out.println("Index not found");
        else
            a[index]=nvalue;;

    }

    public void delete(int []a,int index){
        if(index<0 || index>=a.length)
            System.out.println("Index not found");
        else
            a[index]=0;;

    }

    public int linearSearch(int []a,int svalue){
        for (int i=0;i<a.length;i++) {
            if (svalue == a[i])
                return i;

        }
        return -1;
    }

    public int binarySearch(int []a,int findex,int lindex,int svalue) {
        while (findex<=lindex){
            int mid =(findex+lindex) / 2;
            if (svalue == a[mid])
                return mid;
            if (svalue > a[mid])
                findex=mid+1;
            else if (svalue < a[mid])
                lindex = mid-1;

        }
        return -1;
    }

    public void shift_left_delete(int []a,int index){
        if(index<0 || index>=a.length){
            System.out.println("Index not found");
            return;
        }

        for (int i=index; i<a.length-1;i++){
            a[i]=a[i+1];
        }
        a[a.length-1]=Integer.MIN_VALUE;
    }
}
