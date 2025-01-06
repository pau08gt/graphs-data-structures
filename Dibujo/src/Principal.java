import javax.swing.*;
import java.awt.*;

public class Principal {
    public static void main(String[] args) {
        JFrame ventana=new JFrame();
        ventana.add(new Lienzo());
        ventana.setSize(600,600);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setVisible(true);
    }
}
