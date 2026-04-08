package sort;

import java.awt.EventQueue;

import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import geometry.Donut;
import geometry.Point;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;

public class FrmSort extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private DefaultListModel<Donut> dlm = new DefaultListModel<Donut>();
	private DlgSort dialog = new DlgSort();
	private ArrayList<Donut> list = new ArrayList<Donut>();
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmSort frame = new FrmSort();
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
	public FrmSort() {
		setTitle("Jovana Bugarčić IT4/2024");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel pnlCentar = new JPanel();
		pnlCentar.setBackground(new Color(255, 128, 0));
		contentPane.add(pnlCentar, BorderLayout.CENTER);
		
		JButton btnAdd = new JButton("Add");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dialog.setTitle("Add donut");
				dialog.setVisible(true);
				if (dialog.isOk())
				{
					try 
					{
						int x = Integer.parseInt(dialog.getTxtX().getText());
						int y = Integer.parseInt(dialog.getTxtY().getText());
						int radius = Integer.parseInt(dialog.getTxtRadius().getText());
						int innerRadius = Integer.parseInt(dialog.getTxtInnerRadius().getText());
						Donut donut = new Donut(new Point(x, y), radius, innerRadius);
						list.add(donut);
						dlm.addElement(donut);
						dialog.getTxtX().setText("");
						dialog.getTxtY().setText("");
						dialog.getTxtRadius().setText("");
						dialog.getTxtInnerRadius().setText("");
					}
					catch (NumberFormatException ex)
					{
						JOptionPane.showMessageDialog(null, "Values are not entered!", "Error message!",
								JOptionPane.ERROR_MESSAGE);
					}
				}
			
			}
		});
		btnAdd.setFont(new Font("Arial", Font.BOLD, 10));
		pnlCentar.add(btnAdd);
		
		JButton btnSort = new JButton("Sort");
		btnSort.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				list.sort(null); // kad se stavi null sortira se u rastucem redosledu, dinamicka metoda sort je iz ArrayList
				Collections.reverse(list); //preokrece se
				dlm.clear(); //brise
				for (int i = 0; i < list.size(); i++) { //sortira po compareTo metodi
					dlm.addElement(list.get(i)); 
					}
			}
		});
		btnSort.setFont(new Font("Arial", Font.BOLD, 10));
		pnlCentar.add(btnSort);
		
		JScrollPane scrollPaneSort = new JScrollPane();
		pnlCentar.add(scrollPaneSort);

		JList listSort = new JList();
		listSort.setBackground(new Color(244, 250, 255));
		scrollPaneSort.setViewportView(listSort);
		listSort.setModel(dlm); //spaja se lista i dlm
		
		JPanel pnlSouth = new JPanel();
		pnlSouth.setBackground(new Color(255, 128, 64));
		contentPane.add(pnlSouth, BorderLayout.SOUTH);
		
		JPanel pnlNorth = new JPanel();
		pnlNorth.setForeground(new Color(128, 64, 64));
		contentPane.add(pnlNorth, BorderLayout.NORTH);
		
		JLabel lblNaslov = new JLabel("SORT");
		lblNaslov.setFont(new Font("Times New Roman", Font.BOLD, 14));
		pnlNorth.add(lblNaslov);
		
		
	}

}
