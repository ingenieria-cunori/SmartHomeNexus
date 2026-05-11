/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package gt.edu.cunori.core;

import gt.edu.cunori.adapter.CameraAdapter;
import gt.edu.cunori.adapter.DigitalStream;
import gt.edu.cunori.adapter.OldAnalogCamera;
import gt.edu.cunori.composite.DeviceGroup;
import gt.edu.cunori.composite.LightBulb;
import gt.edu.cunori.facade.SmartMasterPanel;
import gt.edu.cunori.proxy.DoorAccessControl;
import gt.edu.cunori.proxy.MainDoorLock;
import gt.edu.cunori.proxy.SecurityDevice;

/**
 *
 * @author hendr
 */
public class SmartHomeNexus {

    public static void main(String[] args) {
        // 1. Setup Lighting
        DeviceGroup allLights = new DeviceGroup();
        allLights.add(new LightBulb("Living Room"));
        allLights.add(new LightBulb("Kitchen"));

        // 2. Setup Camera
        DigitalStream securityCam = new CameraAdapter(new OldAnalogCamera());

        // 3. Setup Lock
        SecurityDevice door = new DoorAccessControl(new MainDoorLock(), "0909");

        // 4. Setup Master Panel
        SmartMasterPanel panel = new SmartMasterPanel(allLights, securityCam, door);

        // Test Execution
        panel.activateNightMode("0909");
    }
}
