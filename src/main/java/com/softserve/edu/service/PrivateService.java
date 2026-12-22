package com.softserve.edu.service;

public class PrivateService {
    public static final String EXPECTED_DATA = "def";
    public static final String INPUT_DATA = "abc." + EXPECTED_DATA;

    public String getLastText() {
        String text = INPUT_DATA;
        return getLastText(text);
    }

    private String getLastText(String text) {
        return text.substring(text.lastIndexOf(".") + 1);
    }

}
