package com.example.yogaapp.model;

public class YogaPose {
    public String name;
    public String description;
    public String instructions;
    public int imageRes;
    public int videoRes;

    public YogaPose(String name, String description, String instructions, int imageRes, int videoRes) {
        this.name = name;
        this.description = description;
        this.instructions = instructions;
        this.imageRes = imageRes;
        this.videoRes = videoRes;
    }
}