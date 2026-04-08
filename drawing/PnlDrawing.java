package drawing;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;

import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;

public class PnlDrawing extends JPanel {

    private static final long serialVersionUID = 1L;
    private Shape selectedObject;
    private List<Shape> shapes = new ArrayList<>();
    private Point startP;
    private Color backgroundColor = UIManager.getColor("Panel.background");

    /**
     * Create the panel.
     */
    public PnlDrawing() {
        // postavimo pozadinsku boju panela tako da se koristi i kao default za dialoge
        setBackground(backgroundColor);
    }

    public void drawing(MouseEvent e, FrmDrawing frame) { //metoda koja reaguje na klikove iz frame
        Point click = new Point(e.getX(), e.getY()); // "kupi" klik sa ekrana

        switch (frame.getCurrentChoice()) { //na osnovu izbora imamo sledece opcije:
            case "point": {
                DlgPoint dialog = frame.getDialogP(); //otvara se dialog za point
                dialog.setColor(Color.black);
                dialog.printOut(click); // postavlja se tekst sa specifikacijama pointa
                dialog.getTxtX().setEnabled(false);
                dialog.getTxtY().setEnabled(false);

                dialog.setVisible(true);
                if (dialog.isOk()) {
                    Point p = dialog.takePoint(); //pravi se tacka sa zadatim specifikacijama
                    shapes.add(p); //dodajemo u listu
                }
            }
            break;

            case "line": {
                if (startP == null) { // da li je postavljena pocetna tacka
                    startP = click; //ako nije onda je to tacka klika
                } else {
                    Point startPoint = new Point(startP.getX(), startP.getY()); //pocetna postoji
                    Point endPoint = new Point(e.getX(), e.getY()); //prsvimo krajnju
                    Line l = new Line(startPoint, endPoint);
                    l.setColor(frame.getSelectedColor()); //postavlja boju za iscrtavanje

                    DlgLine dialog = frame.getDialogL(); 
                    dialog.setColor(l.getColor()); 
                    dialog.getTxtStartX().setEnabled(false);
                    dialog.getTxtStartY().setEnabled(false);
                    dialog.getTxtEndX().setEnabled(false);
                    dialog.getTxtEndY().setEnabled(false);

                    dialog.printOut(l);
                    dialog.setVisible(true);

                    if (dialog.isOk()) {
                        Line updatedLine = dialog.takeLine(); //azurirana linija iz dialoga
                        shapes.add(updatedLine);
                    }
                    startP = null;
                }
            }
            break;

            case "rectangle": {
                DlgRectangle dialog = frame.getDialogR();

                dialog.setInnerColor(backgroundColor);
                dialog.setBorderColor(Color.BLACK);

                Rectangle tempRectangle = new Rectangle(click, 0, 0); //za koordinate

                dialog.printOut(tempRectangle); //kada se klikne ispisace se samo koordinate kliknute tacke
                dialog.getTxtX().setEnabled(false);
                dialog.getTxtY().setEnabled(false);

                dialog.setVisible(true);
                if (dialog.isOk()) {
                    Rectangle r = dialog.takeRectangle();
                    if (r != null) {
                        r.setBorderColor(dialog.getBorderColor());
                        r.setInnerColor(dialog.getInnerColor());
                        shapes.add(r);
                    }
                    dialog.getTxtHeight().setText("");
                    dialog.getTxtWidth().setText("");
                }
            }
            break;

            case "circle": {
                DlgCircle dialog = frame.getDialogC();

                dialog.setInnerColor(backgroundColor);
                dialog.setBorderColor(Color.BLACK);

                Circle tempCircle = new Circle(click, 0);

                dialog.printOut(tempCircle);
                dialog.getTxtX().setEnabled(false);
                dialog.getTxtY().setEnabled(false);

                dialog.setVisible(true);
                if (dialog.isOk()) {
                    Circle c = dialog.takeCircle();
                    c.setBorderColor(dialog.getBorderColor());
                    c.setInnerColor(dialog.getInnerColor());
                    shapes.add(c);
                }
            }
            break;

            case "donut": {
                DlgDonut dialog = frame.getDialogD();

                dialog.setInnerColor(Color.black);
                dialog.setBorderColor(Color.BLACK);

                Donut tempDonut = new Donut(click, 0, 0);

                dialog.printOut(tempDonut);
                dialog.getTxtX().setEnabled(false);
                dialog.getTxtY().setEnabled(false);

                dialog.setVisible(true);
                if (dialog.isOk()) {
                    Donut d = dialog.takeDonut();
                    if (d != null) {
                        d.setBorderColor(dialog.getBorderColor());
                        d.setInnerColor(dialog.getInnerColor());
                        shapes.add(d);
                    }
                }
                dialog.getTxtRadius().setText("");
                dialog.getTxtInnerRadius().setText("");
            }
            break;

            case "select": {
                for (Shape shape : shapes) { //petlja koja prolazi kroz listu i deselektuje sve oblike
                    shape.setSelected(false);
                }
                for (int i = shapes.size() - 1; i >= 0; i--) { //petlja koja ide u nazad kako bi se selektovao poslednji oblik ("oblik na vrhu")
                    Shape shape = shapes.get(i); 
                    if (shape.contains(e.getX(), e.getY())) { //proverava da li koordinate misa se poklapaju sa contains
                        shape.setSelected(true);
                        selectedObject = shape;
                        break;
                    }
                }
            }
            break;

            case "delete": {
                if (selectedObject == null) {
                    JOptionPane.showMessageDialog(null, "Select shape to delete!", "Error message!",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    
                    shapes.remove(selectedObject); //brise iz liste
                    selectedObject = null;
                }
            }
            break;

            default:
                JOptionPane.showMessageDialog(null, "Choose option!", "Warning!", JOptionPane.INFORMATION_MESSAGE);
        }

        repaint(); //osvezi prikaz
    }

    public void modify(FrmDrawing frame) { //metoda za izmenu
        if (selectedObject == null) {
            return;
        }
        if (selectedObject instanceof Point) {
            DlgPoint dialog = frame.getDialogP(); //otvara se dialog
            dialog.printOut((Point) selectedObject); //prikazuju se specifikacije slektovane tacke
            dialog.getTxtX().setEnabled(true); //omogujuemo unos za izmenu
            dialog.getTxtY().setEnabled(true);
            dialog.setVisible(true); 
            if (dialog.isOk()) {
                Point updatedPoint = dialog.takePoint();
                ((Point) selectedObject).setX(updatedPoint.getX()); //kastujemo jer je shape
                ((Point) selectedObject).setY(updatedPoint.getY());
                ((Point) selectedObject).setColor(updatedPoint.getColor());
            } else {
                selectedObject.setSelected(false);
                selectedObject = null;
            }
        } else if (selectedObject instanceof Line) {
            DlgLine dialog = frame.getDialogL();
            dialog.printOut((Line) selectedObject);
            dialog.getTxtStartX().setEnabled(true);
            dialog.getTxtStartY().setEnabled(true);
            dialog.getTxtEndX().setEnabled(true);
            dialog.getTxtEndY().setEnabled(true);
            dialog.setVisible(true);

            if (dialog.isOk()) {
                Line updatedLine = dialog.takeLine();
                ((Line) selectedObject).getStartPoint().setX(updatedLine.getStartPoint().getX());
                ((Line) selectedObject).getStartPoint().setY(updatedLine.getStartPoint().getY());
                ((Line) selectedObject).getEndPoint().setX(updatedLine.getEndPoint().getX());
                ((Line) selectedObject).getEndPoint().setY(updatedLine.getEndPoint().getY());
                ((Line) selectedObject).setColor(updatedLine.getColor());
            } else {
                selectedObject.setSelected(false);
                selectedObject = null;
            }
        } else if (selectedObject instanceof Rectangle) {
            DlgRectangle dialog = frame.getDialogR();
            dialog.printOut((Rectangle) selectedObject);
            dialog.getTxtX().setEnabled(true);
            dialog.getTxtY().setEnabled(true);
            dialog.setVisible(true);

            if (dialog.isOk()) {
                Rectangle updatedRectangle = dialog.takeRectangle();
                ((Rectangle) selectedObject).getUpperLeftPoint().setX(updatedRectangle.getUpperLeftPoint().getX());
                ((Rectangle) selectedObject).getUpperLeftPoint().setY(updatedRectangle.getUpperLeftPoint().getY());
                ((Rectangle) selectedObject).setHeight(updatedRectangle.getHeight());
                ((Rectangle) selectedObject).setWidth(updatedRectangle.getWidth());
                ((Rectangle) selectedObject).setBorderColor(updatedRectangle.getBorderColor());
                ((Rectangle) selectedObject).setInnerColor(updatedRectangle.getInnerColor());
            } else {
                selectedObject.setSelected(false);
                selectedObject = null;
            }
        } else if (selectedObject instanceof Circle && !(selectedObject instanceof Donut)) { 
            DlgCircle dialog = frame.getDialogC();
            dialog.printOut((Circle) selectedObject);
            dialog.getTxtX().setEnabled(true);
            dialog.getTxtY().setEnabled(true);
            dialog.setVisible(true);
            if (dialog.isOk()) {
                Circle updatedCircle = dialog.takeCircle();
                ((Circle) selectedObject).getCenter().setX(updatedCircle.getCenter().getX());
                ((Circle) selectedObject).getCenter().setY(updatedCircle.getCenter().getY());
                try {
                    ((Circle) selectedObject).setRadius(updatedCircle.getRadius());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                ((Circle) selectedObject).setBorderColor(updatedCircle.getBorderColor());
                ((Circle) selectedObject).setInnerColor(updatedCircle.getInnerColor());
            } else {
                selectedObject.setSelected(false);
                selectedObject = null;
            }
        } else if (selectedObject instanceof Donut) {
            DlgDonut dialog = frame.getDialogD();
            dialog.printOut((Donut) selectedObject);
            dialog.getTxtX().setEnabled(true);
            dialog.getTxtY().setEnabled(true);
            dialog.setVisible(true);

            if (dialog.isOk()) {
                Donut updatedDonut = dialog.takeDonut();
                ((Donut) selectedObject).getCenter().setX(updatedDonut.getCenter().getX());
                ((Donut) selectedObject).getCenter().setY(updatedDonut.getCenter().getY());
                ((Donut) selectedObject).setInnerRadius(updatedDonut.getInnerRadius());
                try {
                    ((Donut) selectedObject).setRadius(updatedDonut.getRadius());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                ((Donut) selectedObject).setBorderColor(updatedDonut.getBorderColor());
                ((Donut) selectedObject).setInnerColor(updatedDonut.getInnerColor());
            } else {
                selectedObject.setSelected(false);
                selectedObject = null;
            }
        }
        repaint();
    }

    public void delete() {
        shapes.remove(selectedObject);
        selectedObject = null;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // iscrtavanje svih oblika iz liste 
        for (Shape s : shapes) {
            if (s != null) {
                s.draw(g);
                
            }
        }

    }

    
    public Shape getSelectedObject() {
        return selectedObject;
    }

    public void setSelectedObject(Shape selectedObject) {
        this.selectedObject = selectedObject;
    }

    public List<Shape> getShapes() {
        return shapes;
    }

    public void setShapes(List<Shape> shapes) {
        this.shapes = shapes;
    }

    public Point getStartP() {
        return startP;
    }

    public void setStartP(Point startP) {
        this.startP = startP;
    }

    public Color getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
    }
}
