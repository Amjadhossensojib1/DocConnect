package com.dalazu.docconnect.model;

public class DateModel {
    private String date;
    private String day;

    public DateModel(String date, String day) {
        this.date = date;
        this.day = day;
    }

    public String getDate() {
        return date;
    }

    public String getDay() {
        return day;
    }
}
