package com.hotel.model;

public class Room {
    private int id;
    private int number;
    private String type; // Single, Double, Luxury
    private double dailyRate;
    private String status; // Available / Occupied

    public Room() {
    }

    public Room(int id, int number, String type, double dailyRate, String status) {
        this.id = id;
        this.number = number;
        this.type = type;
        this.dailyRate = dailyRate;
        this.status = status;
    }

    public Room(int number, String type, double dailyRate, String status) {
        this.number = number;
        this.type = type;
        this.dailyRate = dailyRate;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getDailyRate() { return dailyRate; }
    public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}