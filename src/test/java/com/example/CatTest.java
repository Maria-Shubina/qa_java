package com.example;

import junit.framework.TestCase;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@RunWith(MockitoJUnitRunner.class)
public class CatTest extends TestCase {

    private static final String EXPECTED_SOUND = "Мяу";

    private Cat cat;

    @Mock
    private Feline feline;

    @Before
    public void setUp() {
        cat = new Cat(feline);
    }

    @Test
    public void testGetSound() {
        String sound = cat.getSound();
        assertEquals(EXPECTED_SOUND, sound);
    }

    @Test
    public void testGetFood() throws Exception {
        cat.getFood();
        verify(feline, times(1)).eatMeat();
    }
}