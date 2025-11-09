package model;

public class Room {
    private String name;
    private AirConditioner ac;

    public Room(String name, double initTemp) {
        this.name = name;
        this.ac = new AirConditioner(name + "-AC", initTemp);
    }

    public AirConditioner getAC() {
        return ac;
    }

    public String getName() {
        return name;
    }
}
