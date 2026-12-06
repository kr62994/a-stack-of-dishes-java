package org.example;

import java.util.NoSuchElementException;

public final class DishStack {
    private static final int CAPACITY = 4;

    private final Dish[] dishes = new Dish[CAPACITY];
    private int size;

    public void push(Dish dish) {
        if (size == dishes.length) {
            System.out.println("The stack is full.");
            return;
        }
        dishes[size] = dish;
        size++;
    }

    public Dish pop() {
        Dish dish = peek();
        size--;
        dishes[size] = null;
        return dish;
    }

    public Dish peek() {
        if (size == 0) {
            throw new NoSuchElementException("The stack is empty.");
        }
        return dishes[size - 1];
    }

    public int size() {
        return size;
    }
}