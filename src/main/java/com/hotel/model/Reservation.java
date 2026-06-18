package com.hotel.model;

import java.time.LocalDate;

public class Reservation {
    private int id;
    private Guest guest; // Associação com o Hóspede
    private Room room;   // Associação com o Quarto
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double totalAmount;

    // Construtor vazio
    public Reservation() {
    }

    // Construtor completo (para ler do banco)
    public Reservation(int id, Guest guest, Room room, LocalDate checkIn, LocalDate checkOut, double totalAmount) {
        this.id = id;
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalAmount = totalAmount;
    }

    // Construtor sem ID e sem totalAmount (para o momento inicial do Check-in)
    public Reservation(Guest guest, Room room, LocalDate checkIn) {
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.totalAmount = 0.0;
    }

    // Construtor de 5 parâmetros corrigido (usado no Controller)
    public Reservation(Guest guest, Room room, LocalDate checkIn, LocalDate checkOut, double totalAmount) {
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalAmount = totalAmount;
    }

    // Getters e Setters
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