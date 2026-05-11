/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gt.edu.cunori.composite;

/**
 *
 * @author hendr
 */
public class LightBulb implements HomeElement {

    private final String location;

    public LightBulb(String location) {
        this.location = location;
    }

    @Override
    public void turnOn() {
        System.out.println("Light at " + location + " is ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Light at " + location + " is OFF");
    }
}
