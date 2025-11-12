package com.example;

import junit.framework.TestCase;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@RunWith(MockitoJUnitRunner.class)
public class LionTest extends TestCase {

    private static final String MALE = "Самец";
    private static final String FEMALE = "Самка";
    private static final String UNSUPPORTED_SEX = "Unsupported";
    private static final String EXPECTED_EXCEPTION = "Используйте допустимые значения пола животного - самей или самка";

    Lion lion;

    @Mock
    Feline feline;

    @Before
    public void setUp() throws Exception {
        lion = new Lion(MALE, feline);
    }

    @Test
    public void testGetKittens() {
        lion.getKittens();
        verify(feline, times(1)).getKittens();
    }

    @Test
    public void testDoesHaveManeThrowException() {
        Throwable throwable = catchThrowable(() -> {
            lion = new Lion(UNSUPPORTED_SEX, feline);
        });
        assertThat(throwable)
                .isInstanceOf(Exception.class)
                .hasMessage(EXPECTED_EXCEPTION);
    }

    @Test
    public void testDoesHaveManeIsTrue() throws Exception {
        boolean HaveMane = lion.doesHaveMane();
        assertTrue(HaveMane);
    }

    @Test
    public void testDoesHaveManeIsFalse() throws Exception {
        lion = new Lion(FEMALE, feline);
        boolean HaveMane = lion.doesHaveMane();
        assertFalse(HaveMane);
    }

    @Test
    public void testGetFood() throws Exception {
        lion.getFood();
        verify(feline, times(1)).getFood(anyString());
    }
}