package com.example.demo;
public class Demo {
    public static void main(String[] args) {
        String[] array=new String[10];
        for(int i =0 ; i<10;i++){
            array[i]=""+i;
        }
        SuiteRoom suite = new SuiteRoom(400,array);
        suite.listAmenities();
        System.out.println(suite.toString());
    }
}
