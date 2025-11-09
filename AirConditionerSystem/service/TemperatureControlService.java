package service;

import model.AirConditioner;

public class TemperatureControlService {
    public void autoAdjustAll(AirConditioner[] acs) {
        for (AirConditioner ac : acs) {
            ac.autoAdjust();
        }
    }
}
