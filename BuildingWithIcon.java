import javax.swing.*;

import model.Building;

import java.awt.*;

public class BuildingWithIcon {
    private final Building building;
    private final ImageIcon icon;

    public BuildingWithIcon(Building building, String iconPath) {
        this.building = building;
        ImageIcon original = new ImageIcon(getClass().getResource(iconPath));
        Image scaled = original.getImage().getScaledInstance(64, 64, Image.SCALE_SMOOTH); // boyutu düzəldir
        this.icon = new ImageIcon(scaled);
    }

    public Building getBuilding() {
        return building;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    @Override
    public String toString() {
        return building.getName();
    }
}
