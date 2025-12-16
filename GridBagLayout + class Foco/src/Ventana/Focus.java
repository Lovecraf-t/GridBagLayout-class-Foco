package Ventana;

import javax.swing.*;
import java.awt.event.*;

public class Focus extends FocusAdapter {
    public void focusGained(FocusEvent e){
        JTextField t = (JTextField) e.getSource();
        t.selectAll();
    }
}
