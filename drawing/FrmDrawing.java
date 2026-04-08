package drawing;

import java.awt.EventQueue;
import java.awt.GridBagConstraints;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;

public class FrmDrawing extends JFrame {
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private PnlDrawing pnlDrawing = new PnlDrawing();
	private static FrmDrawing frame;
	private String currentChoice = "";
	private DlgPoint dialogP = new DlgPoint();
	private DlgLine dialogL = new DlgLine();
	private DlgCircle dialogC = new DlgCircle();
	private DlgRectangle dialogR = new DlgRectangle();
	private DlgDonut dialogD = new DlgDonut();
	private Color selectedColor = Color.BLACK; 

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					 frame = new FrmDrawing();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FrmDrawing() {
		if (frame != null)
			return;

		setTitle("Jovana Bugarčić IT4/2024");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel pnlWest = new JPanel();
		pnlWest.setBackground(new Color(128, 255, 0));
		contentPane.add(pnlWest, BorderLayout.WEST);
		GridBagLayout gbl_pnlWest = new GridBagLayout();
		gbl_pnlWest.columnWidths = new int[]{0};
		gbl_pnlWest.rowHeights = new int[]{0};
		gbl_pnlWest.columnWeights = new double[]{Double.MIN_VALUE};
		gbl_pnlWest.rowWeights = new double[]{Double.MIN_VALUE};
		pnlWest.setLayout(gbl_pnlWest);
		
		
		JToggleButton tglBtnPoint = new JToggleButton("Point");
		tglBtnPoint.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setCurrentChoice("point");
				if (pnlDrawing.getSelectedObject() != null) {
					pnlDrawing.getSelectedObject().setSelected(false); 
					pnlDrawing.setSelectedObject(null); 
					pnlDrawing.repaint();
				}
			}
		});
		
		buttonGroup.add(tglBtnPoint);
		tglBtnPoint.setForeground(new Color(255, 255, 255));
		tglBtnPoint.setBackground(new Color(255, 49, 152));
		GridBagConstraints gbc_tglBtnPoint = new GridBagConstraints();
		gbc_tglBtnPoint.anchor = GridBagConstraints.SOUTH;
		gbc_tglBtnPoint.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglBtnPoint.insets = new Insets(0, 0, 5, 0);
		gbc_tglBtnPoint.gridx = 0;
		gbc_tglBtnPoint.gridy = 0;
		pnlWest.add(tglBtnPoint, gbc_tglBtnPoint);
		
		JToggleButton tglBtnLine = new JToggleButton("Line");
		tglBtnLine.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setCurrentChoice("line");
				if (pnlDrawing.getSelectedObject() != null) {
					pnlDrawing.getSelectedObject().setSelected(false);
					pnlDrawing.setSelectedObject(null);
					pnlDrawing.repaint();
				}
			}
		});
		
		buttonGroup.add(tglBtnLine);
		tglBtnLine.setForeground(new Color(255, 255, 255));
		tglBtnLine.setBackground(new Color(255, 49, 152));
		GridBagConstraints gbc_tglBtnLine = new GridBagConstraints();
		gbc_tglBtnLine.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglBtnLine.insets = new Insets(0, 0, 5, 0);
		gbc_tglBtnLine.gridx = 0;
		gbc_tglBtnLine.gridy = 1;
		pnlWest.add(tglBtnLine, gbc_tglBtnLine);

		JToggleButton tglBtnCircle = new JToggleButton("Circle");
		tglBtnCircle.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        setCurrentChoice("circle");           
		        if (pnlDrawing.getSelectedObject() != null) {
		            pnlDrawing.getSelectedObject().setSelected(false);
		            pnlDrawing.setSelectedObject(null);
		            pnlDrawing.repaint();
		        }
		    }
		});
		buttonGroup.add(tglBtnCircle);
		tglBtnCircle.setForeground(new Color(255, 255, 255));
		tglBtnCircle.setBackground(new Color(255, 49, 152));
		GridBagConstraints gbc_tglBtnCircle = new GridBagConstraints();
		gbc_tglBtnCircle.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglBtnCircle.insets = new Insets(0, 0, 5, 0);
		gbc_tglBtnCircle.gridx = 0;
		gbc_tglBtnCircle.gridy = 2;
		pnlWest.add(tglBtnCircle, gbc_tglBtnCircle);

		JToggleButton tglBtnRectangle = new JToggleButton("Rectangle");
		tglBtnRectangle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setCurrentChoice("rectangle");
				if (pnlDrawing.getSelectedObject() != null) {
					pnlDrawing.getSelectedObject().setSelected(false);
					pnlDrawing.setSelectedObject(null);
					pnlDrawing.repaint();
				}
			}
		});
		
		buttonGroup.add(tglBtnRectangle);
		tglBtnRectangle.setForeground(new Color(255, 255, 255));
		tglBtnRectangle.setBackground(new Color(255, 49, 152));
		GridBagConstraints gbc_tglBtnRectangle = new GridBagConstraints();
		gbc_tglBtnRectangle.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglBtnRectangle.insets = new Insets(0, 0, 5, 0);
		gbc_tglBtnRectangle.gridx = 0;
		gbc_tglBtnRectangle.gridy = 3;
		pnlWest.add(tglBtnRectangle, gbc_tglBtnRectangle);

		JToggleButton tglBtnDonut = new JToggleButton("Donut");
		tglBtnDonut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setCurrentChoice("donut");
				if (pnlDrawing.getSelectedObject() != null) {
					pnlDrawing.getSelectedObject().setSelected(false);
					pnlDrawing.setSelectedObject(null);
					pnlDrawing.repaint();
				}
			}
		});
		
		buttonGroup.add(tglBtnDonut);
		tglBtnDonut.setForeground(new Color(255, 255, 255));
		tglBtnDonut.setBackground(new Color(255, 49, 152));
		GridBagConstraints gbc_tglBtnDonut = new GridBagConstraints();
		gbc_tglBtnDonut.fill = GridBagConstraints.HORIZONTAL;
		gbc_tglBtnDonut.gridx = 0;
		gbc_tglBtnDonut.gridy = 4;
		pnlWest.add(tglBtnDonut, gbc_tglBtnDonut);
		
		JPanel pnlSouth = new JPanel();
		pnlSouth.setBackground(new Color(255, 219, 237));
		contentPane.add(pnlSouth, BorderLayout.SOUTH);

		JToggleButton tglBtnSelect = new JToggleButton("Select");
		tglBtnSelect.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setCurrentChoice("select");
			}
		});
		
		buttonGroup.add(tglBtnSelect);
		tglBtnSelect.setForeground(new Color(255, 255, 255));
		tglBtnSelect.setBackground(new Color(255, 49, 152));
		pnlSouth.add(tglBtnSelect);
		
		JToggleButton tglBtnModify = new JToggleButton("Modify");
		tglBtnModify.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (pnlDrawing.getSelectedObject() != null)
					pnlDrawing.modify(frame); 
				else
					JOptionPane.showMessageDialog(null, "There is no selected shape.", "Error message!",
							JOptionPane.ERROR_MESSAGE);
				tglBtnSelect.setSelected(true);
				setCurrentChoice("select");
			}
		});
		
		buttonGroup.add(tglBtnModify);
		tglBtnModify.setForeground(new Color(255, 255, 255));
		tglBtnModify.setBackground(new Color(255, 49, 152));
		pnlSouth.add(tglBtnModify);
		
		JToggleButton tglBtnDelete = new JToggleButton("Delete");
		tglBtnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setCurrentChoice("delete");

				if (pnlDrawing.getSelectedObject() != null)
					pnlDrawing.delete();
				else 
					JOptionPane.showMessageDialog(null, "There is no selected shape.", "Error Message",
							JOptionPane.ERROR_MESSAGE);

				tglBtnSelect.setSelected(true); 
				setCurrentChoice("select");
			}
		});
		
		buttonGroup.add(tglBtnDelete);
		tglBtnDelete.setBackground(new Color(255, 49, 152));
		tglBtnDelete.setForeground(new Color(255, 255, 255));
		pnlSouth.add(tglBtnDelete);
		
		pnlDrawing.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				pnlDrawing.drawing(e, frame);
			}
		});
		
		contentPane.add(pnlDrawing, BorderLayout.CENTER);
		
	}

	public String getCurrentChoice() {
		return currentChoice;
	}

	public void setCurrentChoice(String currentChoice) {
		this.currentChoice = currentChoice;
	}

	public DlgPoint getDialogP() {
		return dialogP;
	}

	public void setDialogP(DlgPoint dialogP) {
		this.dialogP = dialogP;
	}

	public DlgLine getDialogL() {
		return dialogL;
	}

	public void setDialogL(DlgLine dialogL) {
		this.dialogL = dialogL;
	}

	public DlgCircle getDialogC() {
		return dialogC;
	}

	public void setDialogC(DlgCircle dialogC) {
		this.dialogC = dialogC;
	}

	public DlgRectangle getDialogR() {
		return dialogR;
	}

	public void setDialogR(DlgRectangle dialogR) {
		this.dialogR = dialogR;
	}

	public DlgDonut getDialogD() {
		return dialogD;
	}

	public void setDialogD(DlgDonut dialogD) {
		this.dialogD = dialogD;
	}

	public Color getSelectedColor() {
		return selectedColor;
	}

	public void setSelectedColor(Color selectedColor) {
		this.selectedColor = selectedColor;
	}


}
