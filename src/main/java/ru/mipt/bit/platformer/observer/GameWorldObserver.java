package ru.mipt.bit.platformer.observer;

public interface GameWorldObserver {
    void onObjectAdded(Object object);
    void onObjectRemoved(Object object);
}
