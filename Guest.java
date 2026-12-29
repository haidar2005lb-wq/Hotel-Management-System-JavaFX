package com.example.demo;
import java.time.LocalDate;

public class Guest {
    public static int guestsNum =0;
    private LocalDate date=LocalDate.now();;
    private String guestID,firstName,lastName,phone;
    private boolean checkIn=false;
    private int bookedRoomNum=-1;

    //Constructors===========================================================================
    public Guest() {
        guestsNum++;
        guestID=date.toString()+"-"+ guestsNum;
        System.out.println("New guest has been created of ID: " + guestID);
    }
    public Guest(String firstName, String lastName, String phone) {
        guestsNum++;
        guestID=date.toString()+"-"+ guestsNum;
        System.out.println("New guest has been created of ID: " + guestID);

        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }
    //Setter Methods======================================================================
    public void setCheckIn(boolean checkIn) {
        this.checkIn = checkIn;
    }
    public void setBookedRoomNum(int bookedRoomNum) {
        this.bookedRoomNum = bookedRoomNum;
    }
    public void setPhone(String phone) {
        this.phone = phone;
        System.out.println("Guest " + guestID + " phone number has been changed to " + phone);
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
        System.out.println("Guest " + guestID + " Last Name has been changed to " + lastName);
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
        System.out.println("Guest " + guestID + " First Name has been changed to " + firstName);
    }
    //Getter Methods======================================================================
    public static int getGuestNum() {
        return guestsNum;
    }
    public String getGuestID() {
        return guestID;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public boolean isCheckIn() {
        return checkIn;
    }
    public String getPhone() {
        return phone;
    }
    public String getStatus(){
        if(checkIn){return "Checked In";}
        else {return "Unchecked";}
    }
    public int getBookedRoomNum() {
        return bookedRoomNum;
    }

    @Override
    public String toString() {
        String addon;
        if(checkIn){
            addon=",\tChecked In";
        }
        else {
            addon="Not Checked In";
        }
        return "\tguestID=" + guestID + ",\t firstName=" + firstName + ",\t lastName=" + lastName + ",\t phone=" + phone + addon;
    }
}