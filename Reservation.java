package com.example.demo;
public interface Reservation {
    public void checkIn(String guestID,boolean inOut);
    public void bookroom(String guestID, int roomID);
    public void cancelBooking(Room roomF);

}
