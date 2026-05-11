/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gt.edu.cunori.proxy;

/**
 *
 * @author hendr
 */
public class MainDoorLock implements SecurityDevice {

    @Override
    public void unlock() {
        System.out.println("Main door has been UNLOCKED.");
    }

}
