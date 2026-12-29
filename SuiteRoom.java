package com.example.demo;
public class SuiteRoom extends Room{
    String[] amenities;
    private final String roomType="Suite";

    public SuiteRoom(double price, String[] amenities) {
        super(price);
        this.amenities = amenities;
    }
    @Override
    public String getRoomType(){
        return roomType;
    }
    public String[] getAmenities (){
        return amenities;
    }
    public void listAmenities (){
        for(int i = 0;i<amenities.length;i++){
            System.out.print(amenities[i]+" ,");
        }
    }
    @Override
    public String toString(){
        String amenitiesString = "";
        for(int i = 0;i<amenities.length;i++){
            amenitiesString+=(amenities[i]+" ,");
        }
        return super.toString() + ",Room Type:" + roomType + ",Amenities: " + amenitiesString;
    }
    public String amenitiesToString(){
        String Tstring="";
        for(String amenitie:amenities){
            Tstring+=amenitie+",";
        }
        return (Tstring.substring(0,Tstring.length()-1));
    }

}
