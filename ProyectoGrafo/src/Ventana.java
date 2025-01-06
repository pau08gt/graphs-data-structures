import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    Grafo g=new Grafo();
    private JPanel principal;
    private JTabbedPane tabbedPane1;
    private JSpinner spCantidad;
    private JButton button1;
    private JTextField txtX;
    private JTextField txtY;
    private JButton button2;
    private JTextField txtPeso;
    private JTable tblMatriz;

    public Ventana() {
    button1.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            g.inicializar(Integer.parseInt(spCantidad.getValue().toString()));
            configurarTabla();
        }
    });
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int x=Integer.parseInt(txtX.getText());
                int y=Integer.parseInt(txtY.getText());
                int peso=Integer.parseInt(txtPeso.getText());
                g.agregarAristas(new Arista(x,y,peso));
                configurarTabla();
            }
        });
    }

    public void configurarTabla(){
        DefaultTableModel dtm=new DefaultTableModel();
        for(int i=0;i<g.dimension();i++)
           dtm.addColumn(""+i);

        for (int a=0;a<g.dimension();a++){
            Object fila[]=new Object[g.dimension()];
            for(int b=0;b<g.dimension();b++){
                fila[b]=g.matriz[a][b];
            }
            dtm.addRow(fila);
        }
        tblMatriz.setModel(dtm);

    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
