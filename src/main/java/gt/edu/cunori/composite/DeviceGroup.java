/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gt.edu.cunori.composite;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author hendr
 */
public class DeviceGroup implements HomeElement {

    private final List<HomeElement> elements = new ArrayList<>();

    @Override
    public void turnOn() {
        for (HomeElement element : elements) {
            element.turnOn();
        }
    }

    @Override
    public void turnOff() {
        for (HomeElement element : elements) {
            element.turnOff();
        }
    }

    public void add(HomeElement element) {
        this.elements.add(element);
    }

    public void remove(HomeElement element) {
        this.elements.remove(element);
    }

}
