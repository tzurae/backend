package com.cymetrics.sharedpojo.ddd;

import java.io.Serializable;

public interface Identity<T> extends Serializable {

    T value();

    boolean isEmpty();

    T emptyId();

}
