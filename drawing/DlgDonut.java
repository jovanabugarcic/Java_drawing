package drawing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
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
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

import geometry.Donut;
import geometry.Point;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DlgDonut extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtX;
	private JTextField txtY;
	private JTextField txtRadius;
	private JTextField txtInnerRadius;
	private Color defaultInnerButtonColor;
	private Color defaultBorderButtonColor;
	private JButton btnBorderColor;
	private JButton btnInnerColor;
	private Color innerColor;
	private Color borderColor;
	private boolean isOk;

	public static void main(String[] args) {
		try {
			DlgDonut dialog = new DlgDonut();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public DlgDonut() {
		setModal(true);
		setTitle("Add / modify donut");
		setBounds(100, 100, 450, 320);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(255, 219, 237));
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		GridBagLayout gbl_contentPanel = new GridBagLayout();
		gbl_contentPanel.columnWidths = new int[] { 0, 0, 0 };
		gbl_contentPanel.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0 };
		gbl_contentPanel.columnWeights = new double[] { 0.0, 1.0, Double.MIN_VALUE };
		gbl_contentPanel.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
		contentPanel.setLayout(gbl_contentPanel);

		// inicijalne vrednosti boja
		defaultInnerButtonColor = UIManager.getColor("Button.background");
		defaultBorderButtonColor = UIManager.getColor("Button.background");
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
			JLabel lblEmptySpace = new JLabel("EMPTY");
			lblEmptySpace.setForeground(new Color(255, 219, 237));
			GridBagConstraints gbc_lblEmptySpace = new GridBagConstraints();
			gbc_lblEmptySpace.insets = new Insets(0, 0, 5, 5);
			gbc_lblEmptySpace.gridx = 0;
			gbc_lblEmptySpace.gridy = 3;
			contentPanel.add(lblEmptySpace, gbc_lblEmptySpace);
		}
		{
			JLabel lblRadius = new JLabel("Enter radius: ");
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
		{
			JLabel lblInnerRadius = new JLabel("Enter inner radius: ");
			GridBagConstraints gbc_lblInnerRadius = new GridBagConstraints();
			gbc_lblInnerRadius.anchor = GridBagConstraints.EAST;
			gbc_lblInnerRadius.insets = new Insets(0, 0, 5, 5);
			gbc_lblInnerRadius.gridx = 0;
			gbc_lblInnerRadius.gridy = 5;
			contentPanel.add(lblInnerRadius, gbc_lblInnerRadius);
		}
		{
			txtInnerRadius = new JTextField();
			GridBagConstraints gbc_txtInnerRadius = new GridBagConstraints();
			gbc_txtInnerRadius.insets = new Insets(0, 0, 5, 0);
			gbc_txtInnerRadius.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtInnerRadius.gridx = 1;
			gbc_txtInnerRadius.gridy = 5;
			contentPanel.add(txtInnerRadius, gbc_txtInnerRadius);
			txtInnerRadius.setColumns(10);
		}

		// inicijalizacija polja klase za dugmad
		btnInnerColor = new JButton("Inner color");
		btnInnerColor.setFont(new Font("Arial", Font.BOLD, 12));
		btnInnerColor.setBackground(defaultInnerButtonColor);
		btnInnerColor.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				Color c = JColorChooser.showDialog(DlgDonut.this, "Select inner color", innerColor);
				if (c != null) {
					innerColor = c;
					btnInnerColor.setBackground(innerColor);
				}
			}
		});
		GridBagConstraints gbc_btnInnerColor = new GridBagConstraints();
		gbc_btnInnerColor.insets = new Insets(0, 0, 5, 5);
		gbc_btnInnerColor.gridx = 0;
		gbc_btnInnerColor.gridy = 6;
		contentPanel.add(btnInnerColor, gbc_btnInnerColor);

		btnBorderColor = new JButton("Border color");
		btnBorderColor.setFont(new Font("Arial", Font.BOLD, 12));
		btnBorderColor.setBackground(defaultBorderButtonColor);
		btnBorderColor.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				Color c = JColorChooser.showDialog(DlgDonut.this, "Select border color", borderColor);
				if (c != null) {
					borderColor = c;
					btnBorderColor.setBackground(borderColor);
				}
			}
		});
		GridBagConstraints gbc_btnBorder = new GridBagConstraints();
		gbc_btnBorder.insets = new Insets(0, 0, 0, 5);
		gbc_btnBorder.gridx = 0;
		gbc_btnBorder.gridy = 7;
		contentPanel.add(btnBorderColor, gbc_btnBorder);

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
							if (txtX.getText().isEmpty() || txtY.getText().isEmpty() || txtRadius.getText().isEmpty()
									|| txtInnerRadius.getText().isEmpty()) {
								JOptionPane.showMessageDialog(null, "Please, enter a value.", "Error message!",
										JOptionPane.ERROR_MESSAGE);
							} else if ((Integer.parseInt(txtX.getText()) < 0) || (Integer.parseInt(txtY.getText()) < 0)
									|| (Integer.parseInt(txtRadius.getText()) <= 0)
									|| (Integer.parseInt(txtInnerRadius.getText()) <= 0)) {
								JOptionPane.showMessageDialog(null, "Values must be greater than 0.",
										"Error message!", JOptionPane.ERROR_MESSAGE);
							} else if (Integer.parseInt(txtRadius.getText()) <= Integer
									.parseInt(txtInnerRadius.getText())) {
								JOptionPane.showMessageDialog(null, "Radius must be greater than inner radius.",
										"Error message!", JOptionPane.ERROR_MESSAGE);
							} else {
								isOk = true;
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
						// vrati dugmad na default boje 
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

	public void printOut(Donut d) {
		txtX.setText(String.valueOf(d.getCenter().getX()));
		txtY.setText(String.valueOf(d.getCenter().getY()));
		txtRadius.setText(String.valueOf(d.getRadius()));
		txtInnerRadius.setText(String.valueOf(d.getInnerRadius()));
		// prikazi trenutno izabrane boje u dugmadima
		if (d.getInnerColor() != null) {
			innerColor = d.getInnerColor();
			if (btnInnerColor != null) btnInnerColor.setBackground(innerColor);
		}
		if (d.getBorderColor() != null) {
			borderColor = d.getBorderColor();
			if (btnBorderColor != null) btnBorderColor.setBackground(borderColor);
		}
	}

	public Donut takeDonut() {
		if (txtX.getText().isEmpty() || txtY.getText().isEmpty() || txtRadius.getText().isEmpty()
				|| txtInnerRadius.getText().isEmpty()) {
			return null;
		}
		int x = Integer.parseInt(txtX.getText());
		int y = Integer.parseInt(txtY.getText());
		int R = Integer.parseInt(txtRadius.getText());
		int r = Integer.parseInt(txtInnerRadius.getText());

		Point center = new Point(x, y);
		Donut d = new Donut(center, R, r);
		d.setInnerColor(innerColor != null ? innerColor : defaultInnerButtonColor);
		d.setBorderColor(borderColor != null ? borderColor : Color.BLACK);

		return d;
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

	public JTextField getTxtInnerRadius() {
		return txtInnerRadius;
	}

	public void setTxtInnerRadius(JTextField txtInnerRadius) {
		this.txtInnerRadius = txtInnerRadius;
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
