package com.cymetrics.sharedpojo.ddd;

import java.util.Objects;
import java.util.function.Predicate;

/**
 * An abstract class representing a value object in DDD
 *
 * @param <T> the type of the value, which must be comparable
 */
public abstract class ValueObject<T extends Comparable<T>> implements Comparable<ValueObject<T>> {

    protected final T value;

    protected ValueObject(T value) {
        this.value = validate(value);
    }

    protected ValueObject() {
        this.value = null;
    }

    public static <T extends Comparable<T>> ValueObject<T> of(
        T value,
        Predicate<T> validator
    ) {
        Objects.requireNonNull(validator, "Validator cannot be null");
        return new ValueObject<T>(value) {
            @Override
            public int compareTo(ValueObject<T> o) {
                throw new UnsupportedOperationException("Comparison not implemented");
            }

            @Override
            protected Predicate<T> validator() {
                return validator;
            }
        };
    }

    protected abstract Predicate<T> validator();

    protected T validate(T value) {
        if (value == null || !validator().test(value)) {
            throw new IllegalArgumentException("Invalid value " + value);
        }
        return value;
    }

    public T getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ValueObject<?> that = (ValueObject<?>) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[value=" + value + "]";
    }

    @Override
    public int compareTo(ValueObject<T> other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare to null");
        }
        if (value == null || other.value == null) {
            throw new UnsupportedOperationException("value or other type is not comparable");
        }
        return value.compareTo(other.value);
    }

}
