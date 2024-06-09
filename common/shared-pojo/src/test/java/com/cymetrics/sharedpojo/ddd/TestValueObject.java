package com.cymetrics.sharedpojo.ddd;

import org.junit.jupiter.api.Test;

import java.util.Objects;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link ValueObject} class
 */
public class TestValueObject {

    @Test
    void testConstructor() {
        // test valid value
        ValueObject<String> vo = new TTestValueObject<>("valid");
        assertEquals("valid", vo.getValue());
        // test null value
        assertThrows(IllegalArgumentException.class, () -> new TTestValueObject<>(null));
        // test invalid value
        assertThrows(IllegalArgumentException.class, () -> new TTestValueObject<>("invalid"));
    }

    @Test
    void testOf() {
        ValueObject<Integer> vo = ValueObject.of(10, value -> value > 0);
        assertEquals(10, vo.getValue());
        assertThrows(IllegalArgumentException.class, () -> ValueObject.of(null, Objects::nonNull));
        assertThrows(IllegalArgumentException.class, () -> ValueObject.of("", value -> !value.isEmpty()));
        assertThrows(NullPointerException.class, () -> ValueObject.of("value", null));
    }

    @Test
    void testGetValue() {
        ValueObject<String> vo = new TTestValueObject<>("cymetrics");
        assertEquals("cymetrics", vo.getValue());
    }

    @Test
    void testHashCode() {
        ValueObject<String> vo1 = new TTestValueObject<>("cy");
        ValueObject<String> vo2 = new TTestValueObject<>("cy");
        assertEquals(vo1.hashCode(), vo2.hashCode());
    }

    @Test
    void testToString() {
        ValueObject<String> vo = new TTestValueObject<>("cy");
        assertEquals("TTestValueObject[value=cy]", vo.toString());
    }

    @Test
    void testCompareTo() {
        ValueObject<Integer> valueObject1 = new TTestValueObject<>(10);
        ValueObject<Integer> valueObject2 = new TTestValueObject<>(20);
        ValueObject<Integer> valueObject3 = new TTestValueObject<>(10);
        assertTrue(valueObject1.compareTo(valueObject2) < 0);
        assertTrue(valueObject2.compareTo(valueObject1) > 0);
        assertEquals(0, valueObject1.compareTo(valueObject3));
        assertThrows(NullPointerException.class, () -> valueObject1.compareTo(null));
        assertThrows(UnsupportedOperationException.class, () -> ValueObject.of("value", value -> true).compareTo(ValueObject.of("other", value -> true)));
    }

    private static class TTestValueObject<T extends Comparable<T>> extends ValueObject<T> {

        protected TTestValueObject(T value) {
            super(value);
        }

        @Override
        protected Predicate<T> validator() {
            return value -> value != null && !value.equals("invalid");
        }

    }

}
