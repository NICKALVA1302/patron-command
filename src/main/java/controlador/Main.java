/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Light;
import modelo.TV;
import controlador.*;
import vista.ConsoleView;
import vista.RemoteControlGUI;
import javax.swing.SwingUtilities;

/**
 *
 * @author Nick
 */
public class Main {
    public static void main(String[] args) {
        // Crear MODELO
        Light livingRoomLight = new Light("de Sala");
        TV livingRoomTV = new TV("de Sala");
        
        // Crear CONTROLADOR (Patrón Command)
        RemoteControl remote = new RemoteControl();
        
        Command lightOn = new LightOnCommand(livingRoomLight);
        Command lightOff = new LightOffCommand(livingRoomLight);
        Command tvOn = new TVOnCommand(livingRoomTV);
        Command tvOff = new TVOffCommand(livingRoomTV);
        
        remote.setCommand(0, lightOn);
        remote.setCommand(1, lightOff);
        remote.setCommand(2, tvOn);
        remote.setCommand(3, tvOff);
        
        // Seleccionar VISTA
        System.out.println("Selecciona el tipo de interfaz:");
        System.out.println("1. Consola");
        System.out.println("2. GUI (Interfaz Grafica)");
        System.out.print("Opcion: ");
        
        try {
            java.util.Scanner scanner = new java.util.Scanner(System.in);
            int option = scanner.nextInt();
            
            if (option == 2) {
                // Vista GUI
                SwingUtilities.invokeLater(() -> {
                    RemoteControlGUI gui = new RemoteControlGUI(remote, livingRoomLight, livingRoomTV);
                    gui.setVisible(true);
                });
            } else {
                // Vista Consola
                ConsoleView view = new ConsoleView(remote, livingRoomLight, livingRoomTV);
                view.mostrarMenu();
                view.cerrar();
            }
        } catch (Exception e) {
            System.out.println("Error al iniciar. Usando vista por consola...");
            ConsoleView view = new ConsoleView(remote, livingRoomLight, livingRoomTV);
            view.mostrarMenu();
            view.cerrar();
        }
    }
}