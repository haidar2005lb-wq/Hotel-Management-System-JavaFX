package com.example.demo;
public class StandardRoom extends Room {
    private double discount=0;
    private final String roomType="Standard";
    private double price;
    public StandardRoom( double price) {
        super(price);
        this.price=price;
    }
    @Override
    public String getRoomType(){
        return roomType;
    }

    public double applyDiscount(){
            price=((discount/100) * price);
            return price;

    }
    public void setDiscount (double discount){
        if(discount>0 || discount<=100){
            this.discount=discount;
        }else {
        System.out.println("Discount cant be set");}
    }

    @Override
    public String toString() {
        return super.toString()+ "Room Type: " + roomType + ",Discount=" +discount;
    }

    @Override
    public String amenitiesToString() {
        return null;
    }
}