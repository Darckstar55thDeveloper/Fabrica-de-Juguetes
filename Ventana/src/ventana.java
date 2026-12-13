import javax.swing.*;
import java.awt.*;

public class ventana extends JFrame {



    public ventana(){
        setSize(1366,768);
        setTitle("My first window");

        //this.getContentPane().setBackground(Color.darkGray);

        iniciarComponentes();

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }

    private void iniciarComponentes(){
        JPanel panel1 = new JPanel();
        this.getContentPane().add(panel1);
        panel1.setBackground(Color.darkGray);

        JLabel etiqueta = new JLabel("Hellou UI");
        etiqueta.setForeground(Color.white);
        panel1.add(etiqueta);


    }
}
