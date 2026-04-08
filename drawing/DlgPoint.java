package drawing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import geometry.Point;

import java.awt.Color;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.UIManager;

import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DlgPoint extends JDialog {

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();
    private JTextField txtX;
    private JTextField txtY;
    private boolean isOk;
    private Color color;
    private Color defaultButtonColor;
    private JButton btnColor;

    public static void main(String[] args) {
        try {
            DlgPoint dialog = new DlgPoint();
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public DlgPoint() {
        getContentPane().setBackground(new Color(128, 64, 64));
        setBackground(new Color(255, 255, 255));
        setTitle("Modify point");
        setModal(true);
        setBounds(100, 100, 450, 300);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBackground(new Color(255, 128, 192));
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        GridBagLayout gbl_contentPanel = new GridBagLayout();
        gbl_contentPanel.columnWidths = new int[]{0, 0, 0};
        gbl_contentPanel.rowHeights = new int[]{0, 0, 0, 0};
        gbl_contentPanel.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
        gbl_contentPanel.rowWeights = new double[]{0.0, 0.0, 0.0, Double.MIN_VALUE};
        contentPanel.setLayout(gbl_contentPanel);

        {
            JLabel lblX = new JLabel("Enter the x coordinate:");
            lblX.setFont(new Font("Times New Roman", Font.BOLD, 12));
            GridBagConstraints gbc_lblX = new GridBagConstraints();
            gbc_lblX.insets = new Insets(0, 0, 5, 5);
            gbc_lblX.anchor = GridBagConstraints.EAST;
            gbc_lblX.gridx = 0;
            gbc_lblX.gridy = 0;
            contentPanel.add(lblX, gbc_lblX);
        }
        {
            txtX = new JTextField();
            txtX.setFont(new Font("Times New Roman", Font.PLAIN, 12));
            GridBagConstraints gbc_txtX = new GridBagConstraints();
            gbc_txtX.insets = new Insets(0, 0, 5, 0);
            gbc_txtX.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtX.gridx = 1;
            gbc_txtX.gridy = 0;
            contentPanel.add(txtX, gbc_txtX);
            txtX.setColumns(10);
        }
        {
            JLabel lblY = new JLabel("Enter the y coordinate:");
            lblY.setFont(new Font("Times New Roman", Font.BOLD, 12));
            GridBagConstraints gbc_lblY = new GridBagConstraints();
            gbc_lblY.anchor = GridBagConstraints.EAST;
            gbc_lblY.insets = new Insets(0, 0, 5, 5);
            gbc_lblY.gridx = 0;
            gbc_lblY.gridy = 1;
            contentPanel.add(lblY, gbc_lblY);
        }
        {
            txtY = new JTextField();
            txtY.setFont(new Font("Times New Roman", Font.PLAIN, 12));
            GridBagConstraints gbc_txtY = new GridBagConstraints();
            gbc_txtY.insets = new Insets(0, 0, 5, 0);
            gbc_txtY.fill = GridBagConstraints.HORIZONTAL;
            gbc_txtY.gridx = 1;
            gbc_txtY.gridy = 1;
            contentPanel.add(txtY, gbc_txtY);
            txtY.setColumns(10);
        }

        defaultButtonColor = UIManager.getColor("Button.background");

        btnColor = new JButton("Color");
        btnColor.setFont(new Font("Arial", Font.BOLD, 12));
        // postavljam pocetnu pozadinsku boju
        btnColor.setBackground(defaultButtonColor);

        btnColor.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Color c = JColorChooser.showDialog(DlgPoint.this, "Select color", defaultButtonColor);
                if (c != null) {
                    color = c;                // postavi polje klase
                    btnColor.setBackground(color); // btnColor više nije null
                }
            }
        });

        GridBagConstraints gbc_btnColor = new GridBagConstraints();
        gbc_btnColor.insets = new Insets(0, 0, 0, 5);
        gbc_btnColor.gridx = 0;
        gbc_btnColor.gridy = 2;
        contentPanel.add(btnColor, gbc_btnColor);

       
        {
            JPanel buttonPane = new JPanel();
            buttonPane.setBackground(new Color(255, 128, 255));
            buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
            getContentPane().add(buttonPane, BorderLayout.SOUTH);
            {
                JButton okButton = new JButton("OK");
                okButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        try {
                            if (txtX.getText().isEmpty() || txtY.getText().isEmpty()) {
                                JOptionPane.showMessageDialog(null, "Please, enter a value.", "Error message!", JOptionPane.ERROR_MESSAGE);
                            } else if ((Integer.parseInt(txtX.getText()) < 0) || (Integer.parseInt(txtY.getText()) < 0)) {
                                JOptionPane.showMessageDialog(null, "Coordinates must be greater than 0.", "Error message!", JOptionPane.ERROR_MESSAGE);
                            } else {
                                isOk = true;
                                // ne resetujem boju na ok, cuvam izabranu boju
                                setVisible(false);
                            }
                        } catch (NumberFormatException e2) {
                            JOptionPane.showMessageDialog(null, "Values must be integers!", "Error message!", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                });
                okButton.setActionCommand("OK");
                buttonPane.add(okButton);
                getRootPane().setDefaultButton(okButton);
            }
            {
                JButton cancelButton = new JButton("Cancel");
                cancelButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        isOk = false;
                        // vracam boju dugmeta na default i zatvaram
                        btnColor.setBackground(defaultButtonColor);
                        dispose();
                    }
                });
                cancelButton.setActionCommand("Cancel");
                buttonPane.add(cancelButton);
            }
        }
    }

    public Point takePoint() { //koristimo u panelu za specifikaciju tacke
        int x = Integer.parseInt(txtX.getText());
        int y = Integer.parseInt(txtY.getText());
        Point p = new Point(x, y);
        p.setColor(color);
        return p;
    }

    public void printOut(Point p) { //za ispis
        txtX.setText(String.valueOf(p.getX()));
        txtY.setText(String.valueOf(p.getY()));
    }

	public JTextField getTxtX() {
		return txtX;
	}

	public void setTxtX(JTextField txtX) {
		this.txtX = txtX;
	}

	public JTextField getTxtY() {
		return txtY;
	}

	public void setTxtY(JTextField txtY) {
		this.txtY = txtY;
	}

	public boolean isOk() {
		return isOk;
	}

	public void setOk(boolean isOk) {
		this.isOk = isOk;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	public JButton getBtnColor() {
		return btnColor;
	}

	public void setBtnColor(JButton btnColor) {
		this.btnColor = btnColor;
	}

   
}
