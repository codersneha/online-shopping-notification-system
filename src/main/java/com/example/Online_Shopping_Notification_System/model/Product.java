package com.example.Online_Shopping_Notification_System.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class Product implements IObservable {

    private int id;
    private String name;
    private double price;
    private CategoryType category;

    private final List<IObserver> observers = new ArrayList<>();

    @Override
    public void addObserver(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (IObserver observer : observers) {
            observer.display(message);
        }
    }

    @Override
    public void updatePrice(double price) {

        this.setPrice(price);
        notifyObservers("Price dropped for "+ getName()+ "now at"+ getPrice());
    }
}
