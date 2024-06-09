package com.cymetrics.commondeps.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.servlet.http.HttpServletRequest;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class NetworkUtilsTest {

    private HttpServletRequest request;
    private Method isIpMethod;
    private Method isValidIpSegmentMethod;

    @BeforeEach
    void setUp() throws NoSuchMethodException {
        request = mock(HttpServletRequest.class);
        isIpMethod = NetworkUtils.class.getDeclaredMethod("isIp", String.class);
        isIpMethod.setAccessible(true);
        isValidIpSegmentMethod = NetworkUtils.class.getDeclaredMethod("isValidIpSegment", String.class);
        isValidIpSegmentMethod.setAccessible(true);
    }

    @Test
    void testGetDomain_localhost() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("http://localhost:8080/path"));
        String domain = NetworkUtils.getDomainName(request);
        assertEquals("localhost", domain);
    }
    @Test
    void testGetDomainName_normalUrl() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("http://www.example.com/path"));
        String domain = NetworkUtils.getDomainName(request);
        assertEquals(".example.com", domain);
    }

    @Test
    void testGetDomainName_urlWithPort() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("http://www.example.com:8080/path"));
        String domain = NetworkUtils.getDomainName(request);
        assertEquals(".example.com", domain);
    }

    @Test
    void testGetDomainName_multiLevelDomain() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("http://a.b.c.d.com/path"));
        String domain = NetworkUtils.getDomainName(request);
        assertEquals(".c.d.com", domain);
    }

    @Test
    void testGetDomainName_singleLevelDomain() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("http://a.com/path"));
        String domain = NetworkUtils.getDomainName(request);
        assertEquals(".a.com", domain);
    }

    @Test
    void testGetDomainName_ipAddress() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("http://127.0.0.1/path"));
        String domain = NetworkUtils.getDomainName(request);
        assertEquals("127.0.0.1", domain);
    }

    @Test
    void testGetDomainName_invalidUrl() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("invalid_url"));
        assertThrows(IllegalArgumentException.class, () -> NetworkUtils.getDomainName(request));
    }

    @Test
    void testGetDomainName_invalidUrl2() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("x.y.z"));
        assertThrows(IllegalArgumentException.class, () -> NetworkUtils.getDomainName(request));
    }

    @Test
    void testGetDomainName_invalidUrl3() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("httpx://google.com"));
        assertThrows(IllegalArgumentException.class, () -> NetworkUtils.getDomainName(request));
    }

    @Test
    void testGetDomainName_invalidUrl4() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("httpx://www.googl.com.com.com.com"));
        assertThrows(IllegalArgumentException.class, () -> NetworkUtils.getDomainName(request));
    }

    @Test
    void testIsIp_validIpAddress() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        assertTrue((Boolean) isIpMethod.invoke(null, "127.0.0.1"));
        assertTrue((Boolean) isIpMethod.invoke(null,"192.168.0.1"));
    }

    @Test
    void testIsIp_invalidIpAddress() throws InvocationTargetException, IllegalAccessException {
        assertFalse((Boolean) isIpMethod.invoke(null, "127.0.0"));
        assertFalse((Boolean) isIpMethod.invoke(null, "192.168.0.256"));
        assertFalse((Boolean) isIpMethod.invoke(null, "invalid_ip"));
    }

    @Test
    void testIsValidIpSegment_validSegment() throws InvocationTargetException, IllegalAccessException {
        assertTrue((Boolean) isValidIpSegmentMethod.invoke(null, "0"));
        assertTrue((Boolean) isValidIpSegmentMethod.invoke(null, "255"));
        assertTrue((Boolean) isValidIpSegmentMethod.invoke(null, "128"));
    }

    @Test
    void testIsValidIpSegment_invalidSegment() throws InvocationTargetException, IllegalAccessException {
        assertFalse((Boolean) isValidIpSegmentMethod.invoke(null, "-1"));
        assertFalse((Boolean) isValidIpSegmentMethod.invoke(null, "256"));
        assertFalse((Boolean) isValidIpSegmentMethod.invoke(null, "abc"));
        assertFalse((Boolean) isValidIpSegmentMethod.invoke(null, "/5&@!"));
    }

}
