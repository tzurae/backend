package com.cymetrics.commondeps.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;

import static com.cymetrics.commondeps.utils.NetworkUtils.getDomainName;

public final class CookieUtils {

    private static final Logger logger = LoggerFactory.getLogger(CookieUtils.class);

    private static final String UTF_8 = StandardCharsets.UTF_8.name();

    private CookieUtils() {
        throw new IllegalStateException("Utility class");
    }

    public static String getCookieValue(
        HttpServletRequest request,
        String cookieName
    ) {
        return getCookieValue(request, cookieName, false);
    }

    public static String getCookieValue(
        HttpServletRequest request,
        String cookieName,
        boolean isDecoder
    ) {
        return getCookieValue(request, cookieName, isDecoder ? UTF_8 : null);
    }

    public static String getCookieValue(
        HttpServletRequest request,
        String cookieName,
        String encodeString
    ) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null || cookieName == null) {
            return null;
        }
        Optional<Cookie> cookieOpt = Arrays.stream(cookies)
            .filter(cookie -> cookie.getName().equals(cookieName))
            .findFirst();
        if (!cookieOpt.isPresent()) {
            return null;
        }
        try {
            return encodeString == null
                ? cookieOpt.get().getValue()
                : URLDecoder.decode(cookieOpt.get().getValue(), encodeString);
        } catch (UnsupportedEncodingException e) {
            logger.error("Cookie Decode Error", e);
            return null;
        }
    }

    public static void setCookie(
        HttpServletRequest request,
        HttpServletResponse response,
        String cookieName,
        String cookieValue
    ) {
        setCookie(request, response, cookieName, cookieValue, -1, false, UTF_8);
    }

    public static void setCookie(
        HttpServletRequest request,
        HttpServletResponse response,
        String cookieName,
        String cookieValue,
        int cookieMaxage
    ) {
        setCookie(request, response, cookieName, cookieValue, cookieMaxage, false, UTF_8);
    }

    public static void setCookie(
        HttpServletRequest request,
        HttpServletResponse response,
        String cookieName,
        String cookieValue,
        boolean isEncode
    ) {
        setCookie(request, response, cookieName, cookieValue, -1, isEncode, UTF_8);
    }

    public static void setCookie(
        HttpServletRequest request,
        HttpServletResponse response,
        String cookieName,
        String cookieValue,
        int cookieMaxage,
        boolean isEncode
    ) {
        setCookie(request, response, cookieName, cookieValue, cookieMaxage, isEncode, UTF_8);
    }

    public static void setCookie(
        HttpServletRequest request,
        HttpServletResponse response,
        String cookieName,
        String cookieValue,
        int cookieMaxage,
        String encodeString
    ) {
        setCookie(request, response, cookieName, cookieValue, cookieMaxage, true, encodeString);
    }

    public static void deleteCookie(
        HttpServletRequest request,
        HttpServletResponse response,
        String cookieName
    ) {
        setCookie(request, response, cookieName, null, -1, false, UTF_8);
    }

    private static void setCookie(
        HttpServletRequest request,
        HttpServletResponse response,
        String cookieName,
        String cookieValue,
        int cookieMaxage,
        boolean isEncode,
        String encodeString
    ) {
        try {
            if (cookieValue != null && isEncode) {
                cookieValue = URLEncoder.encode(cookieValue, encodeString);
            }
            Cookie cookie = new Cookie(cookieName, cookieValue == null ? "" : cookieValue);
            if (cookieMaxage >= 0) {
                cookie.setMaxAge(cookieMaxage);
            }
            String domainName = getDomainName(request);
            if (domainName != null && !"localhost".equals(domainName)) {
                cookie.setDomain(domainName);
            }
            cookie.setPath("/");
            response.addCookie(cookie);
        } catch (UnsupportedEncodingException e) {
            logger.error("Error encoding cookie value", e);
        }
    }

}
