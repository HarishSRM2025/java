
import java.util.Scanner;

class DynamicArray {
    private static int initialCapacity=16;
    private int arr[];
    private int size,capacity;  

    DynamicArray() {
        arr =new int [initialCapacity];
        size=0;
        capacity=initialCapacity;
    }
    public void add(int val){
        if (size == capacity) {
            expandArray();
        }
        arr[size++]=val;
    }
    private void expandArray(){
        capacity *=2;
        arr= java.util.Arrays.copyOf(arr, capacity);
    }
    public void display(){
        System.out.print("Array values ");
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public void InsertAtPos(int pos,int val){
        if (size == capacity) {
            expandArray();
        }
        for(int i=size-1;i>=pos;i--){
            arr[i+1]=arr[i];
        }
        size++;
        arr[pos]=val;
    }
    
}

public class List {
 public static void main(String[] args) {
    int val,pos;
    DynamicArray list = new DynamicArray();
    Scanner scan = new Scanner(System.in);
    while (true) {
        System.out.println("Enter 1 for add");
        System.out.println("Enter 2 for display");
        System.out.println("Enter 3 for Insert at Position");
        int Choice = scan.nextInt();
        switch (Choice) {
            case 1:
                System.out.println("Enter a Data : ");
                val= scan.nextInt();
                list.add(val);
                break;
            case 2:
                list.display();
                break;
            case 3:
                System.out.println("Enter a postion");
                pos= scan.nextInt();
                System.out.println("Enter a Data : ");
                val= scan.nextInt();
                list.InsertAtPos(pos, val);
                break;
            default:
                System.out.println("Wrong Choice");
                break;
        }        
    }

 }
}