package com.dalazu.docconnect.model;

public class Online {
    private String doctorImage;
    private String onlineButton;

    public Online(String doctorImage, String onlineButton) {
        this.doctorImage = doctorImage;
        this.onlineButton = onlineButton;
    }

    public String getDoctorImage() {
        return doctorImage;
    }

    public void setDoctorImage(String doctorImage) {
        this.doctorImage = doctorImage;
    }

    public String getOnlineButton() {
        return onlineButton;
    }

    public void setOnlineButton(String onlineButton) {
        this.onlineButton = onlineButton;
    }
}
