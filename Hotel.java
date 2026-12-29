package com.example.demo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Hotel implements Reservation {
    public ObservableList<Room> rooms = FXCollections.observableArrayList();
    public ObservableList<Guest> guests = FXCollections.observableArrayList();
    private int roomCount,guestCount;

    public Hotel() {
        roomCount=0;
        guestCount=0;
    }


    public void addRoom(Room room){
        rooms.add(room);
    }
    public void addGuest(Guest guest){
        guests.add(guest);
    }
    public void removeGuest(Guest guest){
        guests.remove(guest);
    }
    public void removeroom(Room room){
        rooms.remove(room);
    }

    public void bookroom (String guestID, int roomID){
        for (Room room : rooms) {
            if(room.getRoomNumber()==roomID){
                if(room.isAvailable()){
                    room.setAvailable(false);
                    room.setbookedGuestID(guestID);
                }
            }
        }
    }
    public void checkIn (String guestID,boolean inOut){
        for (Guest guest : guests) {
            if(guest.getGuestID().equals(guestID)){
                guest.setCheckIn(inOut);
            }
        }
    }
    public String getGuestName (String guestID){
        for (Guest guest : guests) {
            if(guest.getGuestID().equals(guestID)){
                return guest.getFirstName()+" "+guest.getLastName();
            }
        }
        return null;
    }
    public Guest checkGuest(String guestFinder){
        for(Guest guest: guests){
            if(guest.getGuestID().equals(guestFinder) ||
                    guest.getFirstName().equals(guestFinder) ||
                    guest.getLastName().equals(guestFinder) ||
                    guest.getPhone().equals(guestFinder)){
                return guest;
            }
        }
        return null;
    }

    @Override
    public void cancelBooking(Room roomF) {
        for (Room room : rooms) {
            if(room.equals(roomF)){
                room.setAvailable(true);
            }
        }
    }
}
