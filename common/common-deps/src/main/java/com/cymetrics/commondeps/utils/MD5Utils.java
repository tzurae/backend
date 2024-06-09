package com.cymetrics.commondeps.utils;

import org.apache.commons.codec.binary.Hex;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

public class MD5Utils {

	private MD5Utils() {}
	private static final MessageDigest MD5_INSTANCE;

	static {
		try {
			MD5_INSTANCE = MessageDigest.getInstance("MD5");
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException("Unable to get MD5 instance", e);
		}
	}

	public static String getMd5Hex(String input) {
		if (input == null) {
			throw new NullPointerException("Input cannot be null");
		}
		String salt = generateSalt();
		String saltedInput = input + salt;
		byte[] hashBytes = MD5_INSTANCE.digest(saltedInput.getBytes(StandardCharsets.UTF_8));
		return Hex.encodeHexString(hashBytes);
	}

	private static String generateSalt() {
		return UUID.randomUUID().toString();
	}

	public static void main(String[] args) {
		try {
			String md5 = getMd5Hex("cymetrics");
			System.out.println(md5);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
