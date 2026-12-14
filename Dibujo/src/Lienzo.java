import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Collections;

public class Lienzo extends JPanel implements MouseListener {
    private ArrayList<Nodo> vectorNodos;
    private ArrayList<Enlace> vectorEnlaces;
    private Point p1, p2;


    public Lienzo() {
        vectorNodos = new ArrayList<>();
        vectorEnlaces = new ArrayList<>();
        pintarConstelacionOrion();
        this.addMouseListener(this);
    }

    public void pintarConstelacionOrion(){
        Nodo a = new Nodo(100, 170);
        Nodo b = new Nodo(280, 140);
        Nodo c = new Nodo(160, 395);
        Nodo d = new Nodo(230, 370);
        Nodo e = new Nodo(410, 200);
        Nodo f = new Nodo(50, 80);
        Nodo g = new Nodo(340, 345);
        Nodo h = new Nodo(130,590);
        Nodo i = new Nodo(460,550);
        Nodo j = new Nodo(610,200);
        Nodo k = new Nodo(590,150);
        Nodo l = new Nodo(540,110);
        Nodo m = new Nodo(570,260);
        Nodo n = new Nodo(530,300);
        Collections.addAll(vectorNodos, a,b,c,d,e,f,g,h,i,j,k,l,m,n);


        Enlace en1 = new Enlace(a.getX(), a.getY(), b.getX(), b.getY());
        Enlace en2 = new Enlace(a.getX(), a.getY(), f.getX(), f.getY());
        Enlace en3 = new Enlace(e.getX(), e.getY(), b.getX(), b.getY());
        Enlace en4 = new Enlace(c.getX(), c.getY(), d.getX(), d.getY());
        Enlace en5 = new Enlace(g.getX(), g.getY(), d.getX(), d.getY());
        Enlace en6 = new Enlace(e.getX(), e.getY(), g.getX(), g.getY());
        Enlace en7 = new Enlace(a.getX(), a.getY(), c.getX(), c.getY());
        Enlace en8 = new Enlace(h.getX(), h.getY(), i.getX(), i.getY());
        Enlace en9 = new Enlace(c.getX(), c.getY(), h.getX(), h.getY());
        Enlace en10 = new Enlace(g.getX(), g.getY(), i.getX(), i.getY());
        Enlace en11 = new Enlace(e.getX(), e.getY(), j.getX(), j.getY());
        Enlace en12 = new Enlace(j.getX(), j.getY(), k.getX(), k.getY());
        Enlace en13 = new Enlace(k.getX(), k.getY(), l.getX(), l.getY());
        Enlace en14 = new Enlace(j.getX(), j.getY(), m.getX(), m.getY());
        Enlace en15 = new Enlace(m.getX(), m.getY(), n.getX(), n.getY());
        Collections.addAll(vectorEnlaces, en1,en2,en3,en4,en5,en6,en7,en8,en9,en10,en11,en12,en13,en14,en15);
    }

    public void paint(Graphics g) {
        for (Nodo nodo : vectorNodos) {
            nodo.pintar(g);
        }

        for (Enlace enlace : vectorEnlaces) {
            enlace.pintar(g);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            this.vectorNodos.add(new Nodo(e.getX(), e.getY()));
            repaint();
        }
        if (e.getButton() == MouseEvent.BUTTON3) {
            for (Nodo nodo : vectorNodos) {
                if (new Rectangle(nodo.getX() - Nodo.diametro / 2,
                        nodo.getY() - Nodo.diametro / 2, Nodo.diametro, Nodo.diametro).contains(e.getPoint())) {
                    if (p1 == null)
                        p1 = new Point(nodo.getX(), nodo.getY());
                    else {
                        p2 = new Point(nodo.getX(), nodo.getY());
                        this.vectorEnlaces.add(new Enlace(p1.x, p1.y, p2.x, p2.y));
                        repaint();
                        p1 = null;
                        p2 = null;
                    }
                }

            }
        }

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
