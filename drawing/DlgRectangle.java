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

import geometry.Point;
import geometry.Rectangle;

import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DlgRectangle extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtX;
	private JTextField txtY;
	private JTextField txtHeight;
	private JTextField txtWidth;
	private boolean isOk;
	private Color innerColor;
	private Color borderColor;
	private Color defaultInnerButtonColor;
	private Color defaultBorderButtonColor;
	private JButton btnBorderColor;
	private JButton btnInnerColor;

	public static void main(String[] args) {
		try {
			DlgRectangle dialog = new DlgRectangle();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public DlgRectangle() {
		setModal(true);
		setTitle("Add / modify rectangle");
		setBounds(100, 100, 450, 300);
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

		// podrazumevane boje iz UIManager (sigurno nisu null)
		defaultInnerButtonColor = UIManager.getColor("Button.background");
		defaultBorderButtonColor = UIManager.getColor("Button.background");
		innerColor = defaultInnerButtonColor;
		borderColor = Color.BLACK;

		{
			JLabel lblUpperLeft = new JLabel("UPPER LEFT POINT");
			GridBagConstraints gbc_lblUpperLeft = new GridBagConstraints();
			gbc_lblUpperLeft.insets = new Insets(0, 0, 5, 5);
			gbc_lblUpperLeft.gridx = 0;
			gbc_lblUpperLeft.gridy = 0;
			contentPanel.add(lblUpperLeft, gbc_lblUpperLeft);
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
			gbc_lblEmptySpace.fill = GridBagConstraints.VERTICAL;
			gbc_lblEmptySpace.insets = new Insets(0, 0, 5, 5);
			gbc_lblEmptySpace.gridx = 0;
			gbc_lblEmptySpace.gridy = 3;
			contentPanel.add(lblEmptySpace, gbc_lblEmptySpace);
		}
		{
			JLabel lblHeight = new JLabel("Enter the height: ");
			GridBagConstraints gbc_lblHeight = new GridBagConstraints();
			gbc_lblHeight.anchor = GridBagConstraints.EAST;
			gbc_lblHeight.insets = new Insets(0, 0, 5, 5);
			gbc_lblHeight.gridx = 0;
			gbc_lblHeight.gridy = 4;
			contentPanel.add(lblHeight, gbc_lblHeight);
		}
		{
			txtHeight = new JTextField();
			GridBagConstraints gbc_txtHeight = new GridBagConstraints();
			gbc_txtHeight.insets = new Insets(0, 0, 5, 0);
			gbc_txtHeight.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtHeight.gridx = 1;
			gbc_txtHeight.gridy = 4;
			contentPanel.add(txtHeight, gbc_txtHeight);
			txtHeight.setColumns(10);
		}
		{
			JLabel lblWidth = new JLabel("Enter the width: ");
			GridBagConstraints gbc_lblWidth = new GridBagConstraints();
			gbc_lblWidth.anchor = GridBagConstraints.EAST;
			gbc_lblWidth.insets = new Insets(0, 0, 5, 5);
			gbc_lblWidth.gridx = 0;
			gbc_lblWidth.gridy = 5;
			contentPanel.add(lblWidth, gbc_lblWidth);
		}
		{
			txtWidth = new JTextField();
			GridBagConstraints gbc_txtWidth = new GridBagConstraints();
			gbc_txtWidth.insets = new Insets(0, 0, 5, 0);
			gbc_txtWidth.fill = GridBagConstraints.HORIZONTAL;
			gbc_txtWidth.gridx = 1;
			gbc_txtWidth.gridy = 5;
			contentPanel.add(txtWidth, gbc_txtWidth);
			txtWidth.setColumns(10);
		}

		// inicijalizacija polja klase za dugmad
		btnInnerColor = new JButton("Inner color");
		btnInnerColor.setFont(new Font("Arial", Font.BOLD, 12));
		btnInnerColor.setBackground(defaultInnerButtonColor);
		btnInnerColor.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				Color c = JColorChooser.showDialog(DlgRectangle.this, "Select inner color", innerColor);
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
				Color c = JColorChooser.showDialog(DlgRectangle.this, "Select border color", borderColor);
				if (c != null) {
					borderColor = c;
					btnBorderColor.setBackground(borderColor);
				}
			}
		});
		GridBagConstraints gbc_btnBorderColor = new GridBagConstraints();
		gbc_btnBorderColor.insets = new Insets(0, 0, 0, 5);
		gbc_btnBorderColor.gridx = 0;
		gbc_btnBorderColor.gridy = 7;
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
							if (txtX.getText().isEmpty() || txtY.getText().isEmpty() || txtHeight.getText().isEmpty()
									|| txtWidth.getText().isEmpty()) {
								JOptionPane.showMessageDialog(null, "Please, enter a value.", "Error message!",
										JOptionPane.ERROR_MESSAGE);
							} else if ((Integer.parseInt(txtX.getText()) < 0) || (Integer.parseInt(txtY.getText()) < 0)
									|| (Integer.parseInt(txtHeight.getText()) <= 0)
									|| (Integer.parseInt(txtWidth.getText()) <= 0)) {
								JOptionPane.showMessageDialog(null, "Values must be greater than 0.", "Error message!",
										JOptionPane.ERROR_MESSAGE);
							} else {
								isOk = true;
								// ne resetujem izabrane boje; čuvam izbor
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
						// vracam dugmad na default boje 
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

	public void printOut(Rectangle r) {
		txtX.setText(String.valueOf(r.getUpperLeftPoint().getX()));
		txtY.setText(String.valueOf(r.getUpperLeftPoint().getY()));
		txtWidth.setText(String.valueOf(r.getWidth()));
		txtHeight.setText(String.valueOf(r.getHeight()));
		// prikaži boje u dugmadima ako postoje
		if (r.getInnerColor() != null) {
			innerColor = r.getInnerColor();
			if (btnInnerColor != null) btnInnerColor.setBackground(innerColor);
		}
		if (r.getBorderColor() != null) {
			borderColor = r.getBorderColor();
			if (btnBorderColor != null) btnBorderColor.setBackground(borderColor);
		}
	}

	public Rectangle takeRectangle() {
		if (txtX.getText().isEmpty() || txtY.getText().isEmpty() || txtWidth.getText().isEmpty()
				|| txtHeight.getText().isEmpty()) {
			return null;
		}
		int x = Integer.parseInt(txtX.getText());
		int y = Integer.parseInt(txtY.getText());
		int w = Integer.parseInt(txtWidth.getText());
		int h = Integer.parseInt(txtHeight.getText());
		Point p = new Point(x, y);

		Rectangle r = new Rectangle(p, w, h);
		r.setInnerColor(innerColor != null ? innerColor : defaultInnerButtonColor);
		r.setBorderColor(borderColor != null ? borderColor : Color.BLACK);
		return r;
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

	public JTextField getTxtHeight() {
		return txtHeight;
	}

	public void setTxtHeight(JTextField txtHeight) {
		this.txtHeight = txtHeight;
	}

	public JTextField getTxtWidth() {
		return txtWidth;
	}

	public void setTxtWidth(JTextField txtWidth) {
		this.txtWidth = txtWidth;
	}

	public boolean isOk() {
		return isOk;
	}

	public void setOk(boolean isOk) {
		this.isOk = isOk;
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
}
