package CustomArrayList;

import java.util.*;



public class CustomArrayList {
    private int [] arr;
    public static int default_size =10;
    int size = 0;
    public CustomArrayList(){

        this.arr = new int[default_size];
    }
    public CustomArrayList(int size){
        if(size==0){
            this.arr = new int[default_size];
        }
        else{
            this.arr = new int[size];
        }
    }
    void add(int value){
        if(size == arr.length){
            resize();
        }
        arr[size] = value;
        size++;
    }
    void resize(){
        int[] new_arr = new int[arr.length * 2];
        for (int i = 0; i < arr.length; i++) {
            new_arr[i] = arr[i];
        }
        arr = new_arr;

    }
    int getLength(){
        return  arr.length;
    }

    public static void main(String[] args) {
        CustomArrayList list = new CustomArrayList(6);
        list.add(1);
        list.add(2);
        list.add(1);
        list.add(2);
        list.add(1);
        list.add(2);
        list.add(3);
//        list.add("sadfasd");

        int gl = list.getLength();
        System.out.println(gl);
    }
}
