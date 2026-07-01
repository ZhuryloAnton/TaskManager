package com.study.taskmanager.observer;

public interface Subject {
    void addObserver(TaskObserver o);
    void removeObserver(TaskObserver o);
    void notifyObservers(TaskEvent event);
}