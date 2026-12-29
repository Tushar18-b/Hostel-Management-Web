package com.hms.model;

public class Room {
    private String number, activate, roomStatus;
    private int occupancy;
    private final int capacity = 3;
    public Room() {}
    public Room(String number, String activate, String roomStatus) { this(number, activate, roomStatus, 0); }
    public Room(String number, String activate, String roomStatus, int occupancy) {
        this.number=number; this.activate=activate; this.roomStatus=roomStatus; this.occupancy=occupancy;
    }
    public String getNumber(){return number;} public void setNumber(String v){number=v;}
    public String getActivate(){return activate;} public void setActivate(String v){activate=v;}
    public String getRoomStatus(){return roomStatus;} public void setRoomStatus(String v){roomStatus=v;}
    public int getOccupancy(){return occupancy;} public void setOccupancy(int v){occupancy=v;}
    public int getCapacity(){return capacity;}
    public int getAvailableBeds(){return Math.max(0, capacity-occupancy);}
    public String getOccupancyLabel(){return occupancy+"/"+capacity;}
}
