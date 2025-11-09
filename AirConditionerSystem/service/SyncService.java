package service;

import model.AirConditioner;

public class SyncService {
    public void syncTargetTemp(AirConditioner[] acs, double target) {
        for (AirConditioner ac : acs) {
            ac.setTargetTemp(target);
        }
        System.out.println("所有房间温度设定已同步为 " + target + "°C。");
    }
}
