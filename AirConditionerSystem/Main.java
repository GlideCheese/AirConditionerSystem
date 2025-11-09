import model.*;
import service.*;
import util.TimeUtils;

import java.time.LocalDateTime;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {
        Room livingRoom = new Room("客厅", 25.0);
        Room bedroom = new Room("卧室", 27.0);
        Room kitchen = new Room("厨房", 26.0);

        AirConditioner[] acs = {
                livingRoom.getAC(),
                bedroom.getAC(),
                kitchen.getAC()
        };

        SchedulerService scheduler = new SchedulerService();
        TemperatureControlService tempControl = new TemperatureControlService();
        SyncService syncService = new SyncService();

        // 设置同步温度
        syncService.syncTargetTemp(acs, 24.0);

        // 设置定时任务
        LocalDateTime onTime = LocalDateTime.now().plusSeconds(5);
        LocalDateTime offTime = LocalDateTime.now().plusSeconds(20);
        livingRoom.getAC().scheduleOn(onTime);
        livingRoom.getAC().scheduleOff(offTime);

        // 模拟后台调度
        Timer timer = new Timer(true);
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                for (AirConditioner ac : acs) {
                    scheduler.checkSchedule(ac);
                    tempControl.autoAdjustAll(acs);
                }
            }
        }, 0, 2000); // 每2秒检查一次

        // 保持运行（模拟控制台程序）
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        timer.cancel();
        System.out.println("系统运行结束。");
    }
}
