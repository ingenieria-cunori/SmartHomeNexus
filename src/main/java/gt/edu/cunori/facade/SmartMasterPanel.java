/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gt.edu.cunori.facade;

import gt.edu.cunori.adapter.DigitalStream;
import gt.edu.cunori.composite.DeviceGroup;
import gt.edu.cunori.proxy.SecurityDevice;

/**
 *
 * @author hendr
 */
// TODO: Implement the class that provides a simplified interface to the entire system
public class SmartMasterPanel {
    
    private final DeviceGroup lights;
    private final DigitalStream camera;
    private final SecurityDevice doorControl;

    public SmartMasterPanel(DeviceGroup lights, DigitalStream camera, SecurityDevice doorControl) {
        this.lights = lights;
        this.camera = camera;
        this.doorControl = doorControl;
    }

    public void activateNightMode(String pin) {
        System.out.println("--- Activating Night Mode ---");
                
        lights.turnOff();
        camera.streamHD();
        doorControl.unlock();
        
        System.out.println("--- Night Mode Active ---");
    }
}
