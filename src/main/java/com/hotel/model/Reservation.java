package com.hotel.model;

import java.time.LocalDate;

public class Reservation {
    private int id;
    private Guest guest; // Associação com o Hóspede
    private Room room;   // Associação com o Quarto
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double totalAmount;

    public Reservation() {
    }

    public Reservation(int id, Guest guest, Room room, LocalDate checkIn, LocalDate checkOut, double totalAmount) {
        this.id = id;
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalAmount = totalAmount;
    }

    public Reservation(Guest guest, Room room, LocalDate checkIn) {
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.totalAmount = 0.0;
    }

    public Reservation(Guest guest, Room room, LocalDate checkIn, LocalDate checkOut, double totalAmount) {
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalAmount = totalAmount;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Guest getGuest() { return guest; }
    public void setGuest(Guest guest) { this.guest = guest; }

    public Room getRoom() { return room; }
    public void setRoom(Room room) { this.room = room; }

    public LocalDate getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }

    public LocalDate getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}