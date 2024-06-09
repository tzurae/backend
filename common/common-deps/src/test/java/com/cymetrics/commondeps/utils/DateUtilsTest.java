package com.cymetrics.commondeps.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class DateUtilsTest {

    @BeforeEach
    public void setUp() {
        // Setup code if needed
    }

    @Test
    public void testDateIncrease() {
        String isoString = "20230525";
        String fmt = "yyyyMMdd";
        String expectedDate = "20230526";
        String actualDate = DateUtils.dateIncrease(isoString, fmt, Calendar.DATE, 1);
        assertEquals(expectedDate, actualDate);
    }

    @Test
    public void testDateIncreaseInvalidDate() {
        String isoString = "invalid-date";
        String fmt = "yyyyMMdd";
        String actualDate = DateUtils.dateIncrease(isoString, fmt, Calendar.DATE, 1);
        assertNull(actualDate);
    }

    @Test
    public void testRollDayForward() throws ParseException {
        String isoString = "2023-05-25";
        String expectedDate = "2023-05-26";
        String actualDate = DateUtils.roll(isoString, DateUtils.ISO_EXPANDED_DATE_FORMAT, Calendar.DATE, true);
        assertEquals(expectedDate, actualDate);
    }

    @Test
    public void testRollDayBackward() throws ParseException {
        String isoString = "2023-05-25";
        String expectedDate = "2023-05-24";
        String actualDate = DateUtils.roll(isoString, DateUtils.ISO_EXPANDED_DATE_FORMAT, Calendar.DATE, false);
        assertEquals(expectedDate, actualDate);
    }

    @Test
    public void testRollMonthForward() throws ParseException {
        String isoString = "2023-05-25";
        String expectedDate = "2023-06-25";
        String actualDate = DateUtils.roll(isoString, DateUtils.ISO_EXPANDED_DATE_FORMAT, Calendar.MONTH, true);
        assertEquals(expectedDate, actualDate);
    }

    @Test
    public void testRollMonthBackward() throws ParseException {
        String isoString = "2023-05-25";
        String expectedDate = "2023-04-25";
        String actualDate = DateUtils.roll(isoString, DateUtils.ISO_EXPANDED_DATE_FORMAT, Calendar.MONTH, false);
        assertEquals(expectedDate, actualDate);
    }

    @Test
    public void testRollYearForward() throws ParseException {
        String isoString = "2023-05-25";
        String expectedDate = "2024-05-25";
        String actualDate = DateUtils.roll(isoString, DateUtils.ISO_EXPANDED_DATE_FORMAT, Calendar.YEAR, true);
        assertEquals(expectedDate, actualDate);
    }

    @Test
    public void testRollYearBackward() throws ParseException {
        String isoString = "2023-05-25";
        String expectedDate = "2022-05-25";
        String actualDate = DateUtils.roll(isoString, DateUtils.ISO_EXPANDED_DATE_FORMAT, Calendar.YEAR, false);
        assertEquals(expectedDate, actualDate);
    }

    @Test
    public void testRollInvalidDate() {
        String result = DateUtils.roll("invalid-date", DateUtils.ISO_EXPANDED_DATE_FORMAT, Calendar.DATE, true);
        assertNull(result);
    }

    @Test
    public void testRollInvalidFormat() {
        String result = DateUtils.roll("2023-05-25", "invalid-format", Calendar.DATE, true);
        assertNull(result);
    }

    @Test
    public void testStringToDate() {
        String dateText = "2023-05-25";
        Date actualDate = DateUtils.stringToDate(dateText, DateUtils.ISO_EXPANDED_DATE_FORMAT);
        assertNotNull(actualDate);
    }

    @Test
    public void testStringToDateInvalid() {
        String dateText = "invalid-date";
        Date actualDate = DateUtils.stringToDate(dateText, DateUtils.ISO_EXPANDED_DATE_FORMAT);
        assertNull(actualDate);
    }

    @Test
    public void testGetCurrentTimestamp() {
        Timestamp timestamp = DateUtils.getCurrentTimestamp();
        assertNotNull(timestamp);
    }

    @Test
    public void testDateToString() {
        Date date = new Date();
        String dateString = DateUtils.dateToString(date, DateUtils.ISO_EXPANDED_DATE_FORMAT);
        assertNotNull(dateString);
    }

    @Test
    public void testDateToStringNullDate() {
        String dateString = DateUtils.dateToString(null, DateUtils.ISO_EXPANDED_DATE_FORMAT);
        assertNull(dateString);
    }

    @Test
    public void testDateIncreaseByDay() {
        Date date = new Date();
        Date increasedDate = DateUtils.dateIncreaseByDay(date, 1);
        assertNotNull(increasedDate);
    }

    @Test
    public void testDateIncreaseByDayNullDate() {
        assertThrows(NullPointerException.class, () -> {
            DateUtils.dateIncreaseByDay((Date) null, 1);
        });
    }

    @Test
    public void testIsValidDate() {
        String dateStr = "2023-05-25";
        boolean isValid = DateUtils.isValidDate(dateStr, DateUtils.ISO_EXPANDED_DATE_FORMAT);
        assertTrue(isValid);
    }

    @Test
    public void testIsValidDateInvalid() {
        String dateStr = "invalid-date";
        boolean isValid = DateUtils.isValidDate(dateStr, DateUtils.ISO_EXPANDED_DATE_FORMAT);
        assertFalse(isValid);
    }

    @Test
    public void testGetYear() {
        Date date = new Date();
        String year = DateUtils.getYear(date);
        assertNotNull(year);
    }

    @Test
    public void testGetYearNullDate() {
        assertThrows(NullPointerException.class, () -> {
            DateUtils.getYear(null);
        });
    }

    @Test
    public void testGetMonth() {
        Date date = new Date();
        String month = DateUtils.getMonth(date);
        assertNotNull(month);
    }

    @Test
    public void testGetMonthNullDate() {
        assertThrows(NullPointerException.class, () -> {
            DateUtils.getMonth(null);
        });
    }

    @Test
    public void testGetDay() {
        Date date = new Date();
        String day = DateUtils.getDay(date);
        assertNotNull(day);
    }

    @Test
    public void testGetDayNullDate() {
        assertThrows(NullPointerException.class, () -> {
            DateUtils.getDay(null);
        });
    }

    @Test
    public void testGetHour() {
        Date date = new Date();
        String hour = DateUtils.getHour(date);
        assertNotNull(hour);
    }

    @Test
    public void testGetHourNullDate() {
        assertThrows(NullPointerException.class, () -> {
            DateUtils.getHour(null);
        });
    }

    @Test
    public void testGetMinsFromDate() {
        Date date = new Date();
        int mins = DateUtils.getMinsFromDate(date);
        assertTrue(mins >= 0);
    }

    @Test
    public void testGetMinsFromDateNullDate() {
        assertThrows(NullPointerException.class, () -> {
            DateUtils.getMinsFromDate(null);
        });
    }

    @Test
    public void testConvertToDate() {
        String dateStr = "2023-05-25 12:00";
        Date date = DateUtils.convertToDate(dateStr, false);
        assertNotNull(date);
    }

    @Test
    public void testConvertToDateInvalid() {
        String dateStr = "invalid-date";
        Date date = DateUtils.convertToDate(dateStr, false);
        assertNotNull(date); // Should return a fallback date, not null
    }

    @Test
    public void testDateFormat() {
        Date date = new Date();
        int minute = 60;
        String formattedDate = DateUtils.dateFormat(date, minute);
        assertNotNull(formattedDate);
    }

    @Test
    public void testDateFormatNullDate() {
        assertThrows(NullPointerException.class, () -> {
            DateUtils.dateFormat(null, 60);
        });
    }

    @Test
    public void testSDateFormat() {
        String formattedDate = DateUtils.sDateFormat();
        assertNotNull(formattedDate);
    }

    @Test
    public void testGetFirstDateOfThisMonth() {
        String firstDate = DateUtils.getFirstDateOfThisMonth();
        assertNotNull(firstDate);
    }

    @Test
    public void testGetLastDateOfThisMonth() {
        String lastDate = DateUtils.getLastDateOfThisMonth();
        assertNotNull(lastDate);
    }
}
