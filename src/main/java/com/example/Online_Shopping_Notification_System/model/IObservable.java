package com.example.Online_Shopping_Notification_System.model;

public interface IObservable {
    void addObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers(String message);

    void updatePrice(double price);
}
