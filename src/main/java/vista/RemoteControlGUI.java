/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import modelo.Light;
import modelo.TV;
import controlador.RemoteControl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Nick
 */
public class RemoteControlGUI extends JFrame {
    private RemoteControl remote;
    private Light light;
    private TV tv;
    
    private JLabel lightStatusLabel;
    private JLabel tvStatusLabel;
    private JTextArea logArea;
    private JButton undoButton;
    
    public RemoteControlGUI(RemoteControl remote, Light light, TV tv) {
        this.remote = remote;
        this.light = light;
        this.tv = tv;
        
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Control Remoto - Patrón Command + MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        // Panel superior - Estado
        JPanel statusPanel = createStatusPanel();
        add(statusPanel, BorderLayout.NORTH);
        
        // Panel central - Botones
        JPanel buttonsPanel = createButtonsPanel();
        add(buttonsPanel, BorderLayout.CENTER);
        
        // Panel inferior - Log
        JPanel logPanel = createLogPanel();
        add(logPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Estado de Dispositivos"));
        panel.setBackground(new Color(240, 240, 240));
        
        lightStatusLabel = new JLabel("💡 Luz: APAGADA");
        lightStatusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        lightStatusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        tvStatusLabel = new JLabel("📺 TV: APAGADO");
        tvStatusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        tvStatusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        panel.add(lightStatusLabel);
        panel.add(tvStatusLabel);
        
        return panel;
    }
    
    private JPanel createButtonsPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton lightOnBtn = createButton("💡 Encender Luz", new Color(76, 175, 80), 0);
        JButton lightOffBtn = createButton("💡 Apagar Luz", new Color(244, 67, 54), 1);
        JButton tvOnBtn = createButton("📺 Encender TV", new Color(33, 150, 243), 2);
        JButton tvOffBtn = createButton("📺 Apagar TV", new Color(255, 87, 34), 3);
        
        undoButton = createButton("↶ Deshacer", new Color(158, 158, 158), -1);
        undoButton.setEnabled(false);
        
        JButton exitBtn = new JButton("❌ Salir");
        exitBtn.setFont(new Font("Arial", Font.BOLD, 14));
        exitBtn.setBackground(new Color(96, 125, 139));
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFocusPainted(false);
        exitBtn.addActionListener(e -> System.exit(0));
        
        panel.add(lightOnBtn);
        panel.add(lightOffBtn);
        panel.add(tvOnBtn);
        panel.add(tvOffBtn);
        panel.add(undoButton);
        panel.add(exitBtn);
        
        return panel;
    }
    
    private JButton createButton(String text, Color color, int slot) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        
        if (slot >= 0) {
            button.addActionListener(e -> executeCommand(slot));
        } else {
            button.addActionListener(e -> undoCommand());
        }
        
        return button;
    }
    
    private JPanel createLogPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Registro de Acciones"));
        
        logArea = new JTextArea(8, 50);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(45, 45, 45));
        logArea.setForeground(new Color(0, 255, 0));
        
        JScrollPane scrollPane = new JScrollPane(logArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        addLog("Sistema inicializado");
        
        return panel;
    }
    
    private void executeCommand(int slot) {
        remote.pressButton(slot);
        updateStatus();
        addLog("Ejecutado: " + remote.getLastCommandDescription());
        undoButton.setEnabled(true);
    }
    
    private void undoCommand() {
        if (remote.hasHistory()) {
            String desc = remote.getLastCommandDescription();
            remote.pressUndo();
            updateStatus();
            addLog("Deshecho: " + desc);
            undoButton.setEnabled(remote.hasHistory());
        }
    }
    
    private void updateStatus() {
        lightStatusLabel.setText("💡 Luz: " + light.getStatus());
        tvStatusLabel.setText("📺 TV: " + tv.getStatus());
        
        lightStatusLabel.setForeground(light.isOn() ? new Color(76, 175, 80) : Color.DARK_GRAY);
        tvStatusLabel.setForeground(tv.isOn() ? new Color(33, 150, 243) : Color.DARK_GRAY);
    }
    
    private void addLog(String message) {
        String timestamp = new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date());
        logArea.append("[" + timestamp + "] " + message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
}

