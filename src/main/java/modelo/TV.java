/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Nick
 */
public class TV {
    private String location;
    private boolean isOn;
    private int channel;
    
    public TV(String location) {
        this.location = location;
        this.isOn = false;
        this.channel = 1;
    }
    
    public void on() {
        isOn = true;
        channel = 1;
    }
    
    public void off() {
        isOn = false;
    }
    
    public boolean isOn() {
        return isOn;
    }
    
    public String getLocation() {
        return location;
    }
    
    public String getStatus() {
        return isOn ? "ENCENDIDO (Canal " + channel + ")" : "APAGADO";
    }
    
    public int getChannel() {
        return channel;
    }
}
