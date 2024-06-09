package com.cymetrics.commondeps.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;

public final class NetworkUtils {

    private static final Logger logger = LoggerFactory.getLogger(NetworkUtils.class);

    public static String getDomainName(HttpServletRequest request) {
        String serverName = request.getRequestURL().toString().toLowerCase();
        if (!serverName.startsWith("http://") && !serverName.startsWith("https://")) {
            logger.warn("[NetworkUtils] getDomainName illegal argument : {}", serverName);
            throw new IllegalArgumentException("Invalid URL: " + serverName);
        }
        serverName = serverName.split("://")[1];
        int endIndex = serverName.indexOf("/");
        if (endIndex > 0) {
            serverName = serverName.substring(0, endIndex);
        }
        if (serverName.indexOf(":") > 0) {
            serverName = serverName.split(":")[0];
        }
        if (serverName.equals("localhost")) {
            return "localhost";
        }
        if (isIp(serverName)) {
            return serverName;
        }
        String domainPattern = "^([a-zA-Z0-9]+(-[a-zA-Z0-9]+)*\\.)+[a-zA-Z]{2,}$";
        if (!serverName.matches(domainPattern)) {
            logger.warn("[NetworkUtils] getDomainName illegal domain name: {}", domainPattern);
            throw new IllegalArgumentException("Invalid domain name: " + serverName);
        }
        String[] domains = serverName.split("\\.");
        int length = domains.length;
        if (length > 3) {
            return "." + domains[length - 3] + "." + domains[length - 2] + "." + domains[length - 1];
        } else {
            return "." + domains[length - 2] + "." + domains[length - 1];
        }
    }

    private static boolean isIp(String ip) {
        String[] parts = ip.split("\\.");
        if (parts.length != 4) {
            return false;
        }
        return Arrays.stream(parts)
            .allMatch(NetworkUtils::isValidIpSegment);
    }

    private static boolean isValidIpSegment(String part) {
        try {
            int num = Integer.parseInt(part);
            return num >= 0 && num <= 255;
        } catch (NumberFormatException e) {
            logger.warn("Invalid IP segment: {}", part, e);
            return false;
        }
    }

}
