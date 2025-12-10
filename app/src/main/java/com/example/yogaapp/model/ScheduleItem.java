package com.example.yogaapp.model;

public class ScheduleItem {
    public int id;
    public String poseName;
    public String time;
    public int imageRes;
    public int videoRes;
    public int status;

    public ScheduleItem(int id, String poseName, String time, int imageRes, int videoRes, int status) {
        this.id = id;
        this.poseName = poseName;
        this.time = time;
        this.imageRes = imageRes;
        this.videoRes = videoRes;
        this.status = status;
    }
}