package com.example.demo;
public abstract class Room {
    public static int allRoomNum=0;
    private int roomNumber;
    private double price;
    private String roomType,bookedGuestID;
    private boolean isAvailable = true;


    //Constructors===========================================================================

    public Room() {
        allRoomNum++;
        this.roomNumber=allRoomNum;
    }

    public Room(double price) {
        allRoomNum++;
        this.roomNumber=allRoomNum;
        this.price=price;
    }

    //Setter Methods======================================================================


    public void setPrice(double price) {
        this.price = price;
    }
    public void setbookedGuestID(String bookedGuestID){
        this.bookedGuestID=bookedGuestID;
    }
    public void setAvailable(boolean available) {
        if (available){
            isAvailable = available;
            bookedGuestID = null;
        }else{
            isAvailable=false;
        }
    }
    //Getter Methods======================================================================


    public static int getAllRoomNum() {
        return allRoomNum;
    }
    public int getRoomNumber() {
        return roomNumber;
    }
    public double getPrice() {
        return price;
    }
    public abstract String getRoomType();
    public boolean isAvailable() {
        return isAvailable;
    }
    public String getBookedGuestID(){
        return bookedGuestID;
    }

    //=================================


    @Override
    public String toString() {
        return "roomNumber=" + roomNumber + ", price=" + price + ", bookedGuestID='" + bookedGuestID + ", isAvailable=" + isAvailable ;
    }

    public String amenitiesToString() {
        return null;
    }
}