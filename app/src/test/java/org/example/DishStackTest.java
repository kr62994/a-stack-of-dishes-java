package org.example;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DishStackTest {
    private DishStack stack;

    @BeforeEach
    void setUp() {
        stack = new DishStack();
    }

    @Test
    void newStackIsEmpty() {
        assertEquals(0, stack.size());
    }

    @Test
    void peekReturnsTopDishWithoutRemovingIt() {
        Dish dish = new Dish("Blue dish");
        stack.push(dish);

        assertSame(dish, stack.peek());
        assertEquals(1, stack.size());
        assertSame(dish, stack.pop());
    }

    @Test
    void popReturnsDishesInReversePushOrder() {
        Dish firstDish = new Dish("Red dish");
        Dish secondDish = new Dish("Blue dish");
        stack.push(firstDish);
        stack.push(secondDish);

        assertEquals(2, stack.size());
        assertSame(secondDish, stack.pop());
        assertEquals(1, stack.size());
        assertSame(firstDish, stack.pop());
        assertEquals(0, stack.size());
    }
}

