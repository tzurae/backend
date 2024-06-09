package com.cymetrics.commondeps.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MD5UtilsTest {

    @Test
    void testMD5UtilsConstructorIsPrivate() throws NoSuchMethodException {
        assertThrows(IllegalAccessException.class, () -> MD5Utils.class.getDeclaredConstructor().newInstance());
    }

    @Test
    void testGetMd5HexWithEmptyInput() {
        String input = "";
        assertDoesNotThrow(() -> MD5Utils.getMd5Hex(input));
    }

    @Test
    void testGetMd5HexWithNullInput() {
        assertThrows(NullPointerException.class, () -> MD5Utils.getMd5Hex(null));
    }

}
