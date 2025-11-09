package service;

import model.AirConditioner;
import java.time.LocalDateTime;

public class SchedulerService {
    public void checkSchedule(AirConditioner ac) {
        LocalDateTime now = LocalDateTime.now();
        if (ac.getScheduledOnTime() != null && now.isAfter(ac.getScheduledOnTime()) && !ac.isOn()) {
            ac.turnOn();
        }
        if (ac.getScheduledOffTime() != null && now.isAfter(ac.getScheduledOffTime()) && ac.isOn()) {
            ac.turnOff();
        }
    }
}
