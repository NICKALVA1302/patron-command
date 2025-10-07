/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import modelo.Light;
import modelo.TV;
import controlador.RemoteControl;
import java.util.Scanner;

/**
 *
 * @author Nick
 */

public class ConsoleView {
    private RemoteControl remote;
    private Light light;
    private TV tv;
    private Scanner scanner;
    
    public ConsoleView(RemoteControl remote, Light light, TV tv) {
        this.remote = remote;
        this.light = light;
        this.tv = tv;
        this.scanner = new Scanner(System.in);
    }
    
    public void mostrarMenu() {
        boolean exit = false;
        
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   PATRÓN COMMAND + MVC            ║");
        System.out.println("║   Control Remoto Universal        ║");
        System.out.println("╚════════════════════════════════════════╝\n");
        
        while (!exit) {
            mostrarEstadoDispositivos();
            mostrarOpciones();
            
            try {
                int option = scanner.nextInt();
                System.out.println();
                
                switch (option) {
                    case 1:
                        ejecutarComando(0, "Encendiendo luz...");
                        break;
                    case 2:
                        ejecutarComando(1, "Apagando luz...");
                        break;
                    case 3:
                        ejecutarComando(2, "Encendiendo TV...");
                        break;
                    case 4:
                        ejecutarComando(3, "Apagando TV...");
                        break;
                    case 5:
                        deshacer();
                        break;
                    case 6:
                        System.out.println("Hasta luego!");
                        exit = true;
                        break;
                    default:
                        System.out.println("Opcion no valida\n");
                }
            } catch (Exception e) {
                System.out.println(" Error: Ingresa un numero valido\n");
                scanner.nextLine();
            }
        }
    }
    
    private void mostrarEstadoDispositivos() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│ ESTADO DE DISPOSITIVOS         │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│  Luz: " + formatearEstado(light.getStatus()));
        System.out.println("│  TV:  " + formatearEstado(tv.getStatus()));
        System.out.println("└─────────────────────────────────────┘\n");
    }
    
    private String formatearEstado(String estado) {
        return String.format("%-25s│", estado);
    }
    
    private void mostrarOpciones() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│  CONTROL REMOTO                   │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│ 1. Encender Luz                  │");
        System.out.println("│ 2. Apagar Luz                    │");
        System.out.println("│ 3. Encender TV                   │");
        System.out.println("│ 4. Apagar TV                     │");
        System.out.println("│ 5. Deshacer ultima accion        │");
        System.out.println("│ 6. Salir                          │");
        System.out.println("└─────────────────────────────────────┘");
        System.out.print("Selecciona una opción: ");
    }
    
    private void ejecutarComando(int slot, String mensaje) {
        System.out.println("─────────────────────────────────────");
        System.out.println(mensaje);
        remote.pressButton(slot);
        System.out.println(" Comando ejecutado");
        System.out.println("─────────────────────────────────────\n");
        pausa();
    }
    
    private void deshacer() {
        if (remote.hasHistory()) {
            System.out.println("─────────────────────────────────────");
            System.out.println(" Deshaciendo: " + remote.getLastCommandDescription());
            remote.pressUndo();
            System.out.println(" Acción deshecha");
            System.out.println("─────────────────────────────────────\n");
        } else {
            System.out.println(" No hay acciones para deshacer\n");
        }
        pausa();
    }
    
    private void pausa() {
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    public void cerrar() {
        scanner.close();
    }
}
