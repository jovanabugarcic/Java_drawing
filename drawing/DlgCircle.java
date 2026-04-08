package drawing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import geometry.Circle;
import geometry.Point;

import javax.swing.UIManager;

import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DlgCircle extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtX;
	private JTextField txtY;
	private JTextField txtRadius;
	private Color defaultInnerButtonColor;
	private Color defaultBorderButtonColor;
	private Color innerColor;
	private Color borderColor;
	private JButton btnBorderColor;
	private JButton btnInnerColor;
	private boolean isOk;

	public static void main(String[] args) {
		try {
			DlgCircle dialog = new DlgCircle();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public DlgCircle() {
		setModal(true);
		setTitle("Add / modify circle");
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(255, 219, 237));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		GridBagLayout gbl_contentPanel = new GridBagLayout();
		gbl_contentPanel.columnWidths = new int[] { 0, 0, 0 };
		gbl_contentPanel.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_contentPanel.columnWeights = new double[] { 0.0, 1.0, Double.MIN_VALUE };
		gbl_contentPanel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		contentPanel.setLayout(gbl_contentPanel);

		// Inicijalne boje (iz UIManager-a)
		defaultInnerButtonColor = UIManager.getColor("Button.background");
		defaultBorderButtonColor = UIManager.getColor("Button.background");
		// podesi vrednosti da nikad ne budu null
		innerColor = defaultInnerButtonColor;
		borderColor = Color.BLACK;

		{
			JLabel lblCenter = new JLabel("CENTER");
			GridBagConstraints gbc_lblCenter = new GridBagConstraints();
			gbc_lblCenter.insets = new Insets(0, 0, 5, 5);
			gbc_lblCenter.gridx = 0;
			gbc_lblCenter.gridy = 0;
			contentPanel.add(lblCenter, gbc_lblCenter);
		}
		{
			JLabel lblX = new JLabel("Enter the X coordinate: ");
			GridBagConstraints gbc_lblX = new GridBagConstraints();
			gbc_lblX.insets = new Insets(0, 0, 5, 5);
			gbc_lblX.anchor = GridBagConstraints.EAST;
			gbc_lblX.gridx = 0;
			gbc_lblX.gridy = 1;
			contentPanel.add(lblX, gbc_lblX);
		}
		{
			txtX = new JTextField();
			GridBagConstraints gbc_txtX = new GridBagConstraints();
			gbc_txtX.insets = new Insets(0, 0, 5, 0);
			gbc_txtX.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtX.gridx = 1;
			gbc_txtX.gridy = 1;
			contentPanel.add(txtX, gbc_txtX);
			txtX.setColumns(10);
		}
		{
			JLabel lblY = new JLabel("Enter the Y coordinate: ");
			GridBagConstraints gbc_lblY = new GridBagConstraints();
			gbc_lblY.anchor = GridBagConstraints.EAST;
			gbc_lblY.insets = new Insets(0, 0, 5, 5);
			gbc_lblY.gridx = 0;
			gbc_lblY.gridy = 2;
			contentPanel.add(lblY, gbc_lblY);
		}
		{
			txtY = new JTextField();
			GridBagConstraints gbc_txtY = new GridBagConstraints();
			gbc_txtY.insets = new Insets(0, 0, 5, 0);
			gbc_txtY.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtY.gridx = 1;
			gbc_txtY.gridy = 2;
			contentPanel.add(txtY, gbc_txtY);
			txtY.setColumns(10);
		}
		{
			JLabel lblEmptySpace = new JLabel("empty");
			lblEmptySpace.setForeground(new Color(255, 219, 237));
			lblEmptySpace.setFont(new Font("Tahoma", Font.PLAIN, 16));
			GridBagConstraints gbc_lblEmptySpace = new GridBagConstraints();
			gbc_lblEmptySpace.fill = GridBagConstraints.VERTICAL;
			gbc_lblEmptySpace.insets = new Insets(0, 0, 5, 5);
			gbc_lblEmptySpace.gridx = 0;
			gbc_lblEmptySpace.gridy = 3;
			contentPanel.add(lblEmptySpace, gbc_lblEmptySpace);
		}
		{
			JLabel lblRadius = new JLabel("Enter the radius: ");
			GridBagConstraints gbc_lblRadius = new GridBagConstraints();
			gbc_lblRadius.anchor = GridBagConstraints.EAST;
			gbc_lblRadius.insets = new Insets(0, 0, 5, 5);
			gbc_lblRadius.gridx = 0;
			gbc_lblRadius.gridy = 4;
			contentPanel.add(lblRadius, gbc_lblRadius);
		}
		{
			txtRadius = new JTextField();
			GridBagConstraints gbc_txtRadius = new GridBagConstraints();
			gbc_txtRadius.insets = new Insets(0, 0, 5, 0);
			gbc_txtRadius.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtRadius.gridx = 1;
			gbc_txtRadius.gridy = 4;
			contentPanel.add(txtRadius, gbc_txtRadius);
			txtRadius.setColumns(10);
		}

		// inicijalizacija polja klase 
		btnInnerColor = new JButton("Inner color");
		btnInnerColor.setFont(new Font("Arial", Font.BOLD, 12));
		btnInnerColor.setBackground(defaultInnerButtonColor);
		btnInnerColor.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				Color c = JColorChooser.showDialog(DlgCircle.this, "Select inner color", innerColor);
				if (c != null) {
					innerColor = c;
					btnInnerColor.setBackground(innerColor);
				}
			}
		});
		GridBagConstraints gbc_btnInnerColor = new GridBagConstraints();
		gbc_btnInnerColor.insets = new Insets(0, 0, 5, 5);
		gbc_btnInnerColor.gridx = 0;
		gbc_btnInnerColor.gridy = 5;
		contentPanel.add(btnInnerColor, gbc_btnInnerColor);

		btnBorderColor = new JButton("Border color");
		btnBorderColor.setFont(new Font("Arial", Font.BOLD, 12));
		btnBorderColor.setBackground(defaultBorderButtonColor);
		btnBorderColor.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				Color c = JColorChooser.showDialog(DlgCircle.this, "Select border color", borderColor);
				if (c != null) {
					borderColor = c;
					btnBorderColor.setBackground(borderColor);
				}
			}
		});
		GridBagConstraints gbc_btnBorderColor = new GridBagConstraints();
		gbc_btnBorderColor.insets = new Insets(0, 0, 0, 5);
		gbc_btnBorderColor.gridx = 0;
		gbc_btnBorderColor.gridy = 6;
		contentPanel.add(btnBorderColor, gbc_btnBorderColor);

		{
			JPanel buttonPane = new JPanel();
			buttonPane.setBackground(new Color(255, 0, 255));
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("OK");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						try {
							if (txtX.getText().isEmpty() || txtY.getText().isEmpty() || txtRadius.getText().isEmpty()) {
								JOptionPane.showMessageDialog(null, "Please, enter a value.", "Error message!",
										JOptionPane.ERROR_MESSAGE);
							} else if ((Integer.parseInt(txtX.getText()) < 0) || (Integer.parseInt(txtY.getText()) < 0)
									|| (Integer.parseInt(txtRadius.getText()) <= 0)) {
								JOptionPane.showMessageDialog(null, "Values must be greater than 0.", "Error message!",
										JOptionPane.ERROR_MESSAGE);
							} else {
								isOk = true;
								// ne resetujem izabrane boje, čuvam izbor
								setVisible(false);
							}
						} catch (NumberFormatException e2) {
							JOptionPane.showMessageDialog(null, "Values must be integers!", "Error message!",
									JOptionPane.ERROR_MESSAGE);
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
						// vraćamo dugmad na default boje (neobavezno)
						if (btnInnerColor != null) btnInnerColor.setBackground(defaultInnerButtonColor);
						if (btnBorderColor != null) btnBorderColor.setBackground(defaultBorderButtonColor);
						dispose();
					}
				});
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}

	public void printOut(Circle c) {
		txtX.setText(String.valueOf(c.getCenter().getX()));
		txtY.setText(String.valueOf(c.getCenter().getY()));
		txtRadius.setText(String.valueOf(c.getRadius()));
		// prikaz trenutnih boja u dugmadima
		if (c.getInnerColor() != null) {
			innerColor = c.getInnerColor();
			btnInnerColor.setBackground(innerColor);
		}
		if (c.getBorderColor() != null) {
			borderColor = c.getBorderColor();
			btnBorderColor.setBackground(borderColor);
		}
	}

	public Circle takeCircle() { //u panelu koristimo za specifikaciju kruga
		int x = Integer.parseInt(txtX.getText());
		int y = Integer.parseInt(txtY.getText());
		int r = Integer.parseInt(txtRadius.getText());
		Circle c = new Circle(new Point(x, y), r);
		// ako korisnik nije izabrao boje, koristi default vrednosti
		c.setInnerColor(innerColor != null ? innerColor : defaultInnerButtonColor);
		c.setBorderColor(borderColor != null ? borderColor : Color.BLACK);
		return c;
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

	public JTextField getTxtRadius() {
		return txtRadius;
	}

	public void setTxtRadius(JTextField txtRadius) {
		this.txtRadius = txtRadius;
	}

	public Color getInnerColor() {
		return innerColor;
	}

	public void setInnerColor(Color innerColor) {
		this.innerColor = innerColor;
		if (btnInnerColor != null) btnInnerColor.setBackground(innerColor);
	}

	public Color getBorderColor() {
		return borderColor;
	}

	public void setBorderColor(Color borderColor) {
		this.borderColor = borderColor;
		if (btnBorderColor != null) btnBorderColor.setBackground(borderColor);
	}

	public boolean isOk() {
		return isOk;
	}

	public void setOk(boolean isOk) {
		this.isOk = isOk;
	}
}
