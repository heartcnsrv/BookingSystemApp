package com.example.bookingsystem.objectClass;

public class RoomDetailsAndInformation {
    private String roomName, roomLocation, checkInBookingDate, checkOutBookingDate, roomDetails, roomPrice, roomImage;

    // Constructor with parameters
    public RoomDetailsAndInformation(String roomName, String checkInBookingDate, String checkOutBookingDate, String roomDetails, String roomPrice, String roomImage, String roomLocation) {
        this.roomName = roomName;
        this.checkInBookingDate = checkInBookingDate;
        this.checkOutBookingDate = checkOutBookingDate;
        this.roomDetails = roomDetails;
        this.roomPrice = roomPrice;
        this.roomImage = roomImage;
        this.roomLocation = roomLocation;
    }

    // Default constructor for Firestore
    public RoomDetailsAndInformation() {}

    // Getter methods
    public String getRoomName() {
        return roomName;
    }

    public String getCheckInBookingDate() {
        return checkInBookingDate;
    }

    public String getCheckOutBookingDate() {
        return checkOutBookingDate;
    }

    public String getRoomDetails() {
        return roomDetails;
    }

    public String getRoomPrice() {
        return roomPrice;
    }

    public String getRoomImage() {
        return roomImage;
    }

    public String getRoomLocation() {
        return roomLocation;
    }

    // Setter methods
    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public void setCheckInBookingDate(String checkInBookingDate) {
        this.checkInBookingDate = checkInBookingDate;
    }

    public void setCheckOutBookingDate(String checkOutBookingDate) {
        this.checkOutBookingDate = checkOutBookingDate;
    }

    public void setRoomDetails(String roomDetails) {
        this.roomDetails = roomDetails;
    }

    public void setRoomPrice(String roomPrice) {
        this.roomPrice = roomPrice;
    }

    public void setRoomImage(String roomImage) {
        this.roomImage = roomImage;
    }

    public void setRoomLocation(String roomLocation) {
        this.roomLocation = roomLocation;
    }
}
