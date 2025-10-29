package com.example.Pantrix2;

import java.time.LocalDate;

public class Produkt2{
    private String name;
    private double price;
    private String description;

    private LocalDate expiryDate;

    public Produkt2(String name, double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }

    // Neuer, überladener Konstruktor, damit Aufrufe mit (String, LocalDate) funktionieren
    public Produkt2(String name, LocalDate expiryDate) {
        this.name = name;
        this.expiryDate = expiryDate;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }


}
