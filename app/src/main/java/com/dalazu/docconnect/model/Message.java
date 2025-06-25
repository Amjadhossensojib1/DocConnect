package com.dalazu.docconnect.model;

public class Message {
    private String messagedocImg;
    private String messagedocOnline;
    private String messagedocName;
    private String recentMessage;

    public Message(String messagedocImg, String messagedocOnline, String messagedocName, String recentMessage) {
        this.messagedocImg = messagedocImg;
        this.messagedocOnline = messagedocOnline;
        this.messagedocName = messagedocName;
        this.recentMessage = recentMessage;
    }

    public String getMessagedocImg() {
        return messagedocImg;
    }

    public void setMessagedocImg(String messagedocImg) {
        this.messagedocImg = messagedocImg;
    }

    public String getMessagedocOnline() {
        return messagedocOnline;
    }

    public void setMessagedocOnline(String messagedocOnline) {
        this.messagedocOnline = messagedocOnline;
    }

    public String getMessagedocName() {
        return messagedocName;
    }

    public void setMessagedocName(String messagedocName) {
        this.messagedocName = messagedocName;
    }

    public String getRecentMessage() {
        return recentMessage;
    }

    public void setRecentMessage(String recentMessage) {
        this.recentMessage = recentMessage;
    }
}
