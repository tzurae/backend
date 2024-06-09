package com.cymetrics.commondeps.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import static com.cymetrics.commondeps.utils.NetworkUtils.getDomainName;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

public class CookieUtilsTest {

    private HttpServletRequest request;

    private HttpServletResponse response;

    @BeforeEach
    void setUp() {
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        when(request.getRequestURL()).thenReturn(new StringBuffer("http://www.example.com/path"));
    }

    @Test
    void testGetCookieValue_CookieExists_NoDecoding() {
        Cookie cookie = new Cookie("test123", "test123");
        when(request.getCookies()).thenReturn(new Cookie[]{cookie});
        String value = CookieUtils.getCookieValue(request, "test123");
        assertEquals("test123", value);
    }

    @Test
    void testGetCookieValue_CookieExists_WithDecoding() {
        String encodedValue = URLEncoder.encode("testValue", StandardCharsets.UTF_8);
        Cookie cookie = new Cookie("testCookie", encodedValue);
        when(request.getCookies()).thenReturn(new Cookie[]{cookie});
        String value = CookieUtils.getCookieValue(request, "testCookie", true);
        assertEquals("testValue", value);
    }

    @Test
    void testGetCookieValue_CookieDoesNotExist() {
        when(request.getCookies()).thenReturn(null);
        String value = CookieUtils.getCookieValue(request, "testCookie");
        assertNull(value);
    }

    @Test
    void testSetCookie_Normal() throws UnsupportedEncodingException {
        String cookieName = "test123";
        String cookieValue = "test123";
        String encodeValue = URLEncoder.encode(cookieValue, StandardCharsets.UTF_8);
        CookieUtils.setCookie(request, response, cookieName, cookieValue);
        verify(response)
            .addCookie(
                argThat(
                    cookie -> cookie.getName().equals(cookieName) && cookie.getValue().equals(encodeValue)
                )
            );
    }

    @Test
    void testSetCookie_WithMaxAge() {
        String cookieName = "testCookie";
        String cookieValue = "testValue";
        int maxAge = 3600;
        String encodedValue = URLEncoder.encode(cookieValue, StandardCharsets.UTF_8);
        CookieUtils.setCookie(request, response, cookieName, cookieValue, maxAge);
        verify(response).addCookie(argThat(cookie ->
                                               cookie.getName().equals(cookieName) &&
                                                   cookie.getValue().equals(encodedValue) &&
                                                   cookie.getMaxAge() == maxAge
        ));
    }

    @Test
    void testDeleteCookie() {
        String cookieName = "testCookie";
        CookieUtils.deleteCookie(request, response, cookieName);
        verify(response).addCookie(argThat(cookie ->
                                               cookie.getName().equals(cookieName) &&
                                                   cookie.getValue().isEmpty() &&
                                                   cookie.getMaxAge() == -1
        ));
    }

    @Test
    void testGetDomainName_ValidDomain() {
        when(request.getRequestURL()).thenReturn(new StringBuffer("http://www.example.com/path"));
        String domain = getDomainName(request);
        assertEquals(".example.com", domain);
    }

}
