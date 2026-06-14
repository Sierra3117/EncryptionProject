package source;

import javax.swing.*;
import java.awt.event.*;

public class TestExe extends JFrame implements KeyListener {
    public TestExe() {
        this.addKeyListener(this);
        this.setSize(400, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println("Key Pressed: " + KeyEvent.getKeyText(e.getKeyCode()));
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // This can be used for handling additional logic
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // This can be used for processing typed characters
    }

    public static void main(String[] args) {
        new TestExe();
    }
}