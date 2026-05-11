/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gt.edu.cunori.adapter;

/**
 *
 * @author hendr
 */
// TODO: Implement the class that makes the OldAnalogCamera compatible 
// with the DigitalStream interface.
public class CameraAdapter implements DigitalStream {

    private final OldAnalogCamera legacyCamera;

    public CameraAdapter(OldAnalogCamera camera) {
        this.legacyCamera = camera;
    }

    @Override
    public void streamHD() {
        System.out.println("[Adapter] Converting analog signal to Digital HD...");
        this.legacyCamera.captureAnalogVideo();
    }
}
