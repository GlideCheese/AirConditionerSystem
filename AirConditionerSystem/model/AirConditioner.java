package model;

import java.time.LocalDateTime;

public class AirConditioner {
    private String id;
    private boolean isOn;
    private double currentTemp;
    private double targetTemp;
    private LocalDateTime scheduledOnTime;
    private LocalDateTime scheduledOffTime;

    public AirConditioner(String id, double initTemp) {
        this.id = id;
        this.currentTemp = initTemp;
        this.targetTemp = initTemp;
        this.isOn = false;
    }

    public void turnOn() {
        isOn = true;
        System.out.println(id + " 空调已开启。");
    }

    public void turnOff() {
        isOn = false;
        System.out.println(id + " 空调已关闭。");
    }

    public void setTargetTemp(double targetTemp) {
        this.targetTemp = targetTemp;
        System.out.println(id + " 目标温度设为 " + targetTemp + "°C");
    }

    public void autoAdjust() {
        if (!isOn)
            return;
        if (currentTemp < targetTemp)
            currentTemp += 0.5;
        else if (currentTemp > targetTemp)
            currentTemp -= 0.5;
        System.out.println(id + " 当前温度: " + String.format("%.1f", currentTemp) + "°C");
    }

    public void scheduleOn(LocalDateTime time) {
        scheduledOnTime = time;
    }

    public void scheduleOff(LocalDateTime time) {
        scheduledOffTime = time;
    }

    public boolean isOn() {
        return isOn;
    }

    public String getId() {
        return id;
    }

    public double getTargetTemp() {
        return targetTemp;
    }

    public LocalDateTime getScheduledOnTime() {
        return scheduledOnTime;
    }

    public LocalDateTime getScheduledOffTime() {
        return scheduledOffTime;
    }
}
