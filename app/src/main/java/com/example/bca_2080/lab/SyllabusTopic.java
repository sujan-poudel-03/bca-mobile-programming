package com.example.bca_2080.lab;

public class SyllabusTopic {
    private final String unit;
    private final String topic;
    private final Class<?> targetActivity;

    public SyllabusTopic(String unit, String topic, Class<?> targetActivity) {
        this.unit = unit;
        this.topic = topic;
        this.targetActivity = targetActivity;
    }

    public String getUnit() {
        return unit;
    }

    public String getTopic() {
        return topic;
    }

    public Class<?> getTargetActivity() {
        return targetActivity;
    }
}