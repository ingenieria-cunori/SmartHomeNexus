 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gt.edu.cunori.proxy;

/**
 *
 * @author hendr
 */
public class DoorAccessControl implements SecurityDevice{
    private final String secretPin = "0909";   
    private final MainDoorLock realLock;
    private final String providedPin;
    
    public DoorAccessControl(MainDoorLock realLock, String providedPin) {
        this.realLock = realLock;
        this.providedPin = providedPin;
    }
    
    @Override
    public void unlock() {
        if (this.secretPin.equals(this.providedPin)) {
            System.out.println("[Proxy] PIN Correct. Access Granted.");
            this.realLock.unlock();
        } else {
            System.out.println("[Proxy] Access DENIED: Invalid PIN.");
        }
    }
}
