package stack;

import java.awt.EventQueue;
import java.util.Stack;

import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JOptionPane;

import geometry.Donut;
import geometry.Point;

import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class FrmStack extends JFrame {

	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private DefaultListModel<Donut> dlm = new DefaultListModel<Donut>(); //dinamicki dodaje elemente, da ih ne bismo pisali rucno
	private Stack<Donut> stack = new Stack<Donut>();
	private DlgDonut dialog = new DlgDonut();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmStack frame = new FrmStack();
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
	public FrmStack() {
		setTitle("Jovana Bugarčić IT4/2024");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel pnlCentar = new JPanel();
		pnlCentar.setBackground(new Color(0, 128, 128));
		contentPane.add(pnlCentar, BorderLayout.CENTER);
		
		JButton btnAdd = new JButton("Add");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dialog.setTitle("Add donut");
				dialog.setVisible(true);
				if (dialog.isOk())
				{
					try {
						int x = Integer.parseInt(dialog.getTxtX().getText());
						int y = Integer.parseInt(dialog.getTxtY().getText());
						int radius = Integer.parseInt(dialog.getTxtRadius().getText());
						int innerRadius = Integer.parseInt(dialog.getTxtInnerRadius().getText());
						Donut donut = new Donut(new Point(x, y), radius, innerRadius);
						stack.push(donut); //element na vrh
						dlm.add(0, donut); //lifo princip
						dialog.getTxtX().setText("");
						dialog.getTxtY().setText("");
						dialog.getTxtRadius().setText("");
						dialog.getTxtInnerRadius().setText("");
					}
					catch (NumberFormatException ex)
					{
						JOptionPane.showMessageDialog(null, "Values are not entered!", "Error message!", JOptionPane.ERROR_MESSAGE);
					}
				}
			}
		});
		btnAdd.setFont(new Font("Arial", Font.BOLD, 10));
		pnlCentar.add(btnAdd);
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!dlm.isEmpty())
				{
					dialog.setTitle("Remove donut");
					Donut donut = stack.peek(); //uzima prvu vrednost liste i dodeljuje ga u donut
					dialog.getTxtX().setText(Integer.toString(donut.getCenter().getX()));
					dialog.getTxtY().setText(Integer.toString(donut.getCenter().getY()));
					dialog.getTxtRadius().setText(Integer.toString(donut.getRadius()));
					dialog.getTxtInnerRadius().setText(Integer.toString(donut.getInnerRadius()));
					dialog.getTxtX().setEnabled(false);
					dialog.getTxtY().setEnabled(false);
					dialog.getTxtRadius().setEnabled(false);
					dialog.getTxtInnerRadius().setEnabled(false);
					dialog.setVisible(true);
					if (dialog.isOk())
					{
						stack.pop();
						dlm.removeElementAt(0);//brisanje lifo
						dialog.getTxtX().setText("");
						dialog.getTxtY().setText("");
						dialog.getTxtRadius().setText("");
						dialog.getTxtInnerRadius().setText("");
						dialog.getTxtX().setEnabled(true);
						dialog.getTxtY().setEnabled(true);
						dialog.getTxtRadius().setEnabled(true);
						dialog.getTxtInnerRadius().setEnabled(true);
					}
				}
				else
				{
					JOptionPane.showMessageDialog(null, "Stack is empty!", "Information", JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		btnDelete.setFont(new Font("Arial", Font.BOLD, 10));
		pnlCentar.add(btnDelete);
		
		JScrollPane scrollPaneStack = new JScrollPane();
		pnlCentar.add(scrollPaneStack);
		
		JList listStack = new JList();
		scrollPaneStack.setViewportView(listStack);
		listStack.setModel(dlm); //povezuje
		
		JPanel pnlSouth = new JPanel();
		pnlSouth.setBackground(new Color(238, 238, 247));
		contentPane.add(pnlSouth, BorderLayout.SOUTH);
		
		JLabel lblNaslov = new JLabel("DONUT STACK");
		lblNaslov.setHorizontalAlignment(SwingConstants.CENTER);
		lblNaslov.setFont(new Font("Arial", Font.BOLD, 12));
		lblNaslov.setBackground(new Color(255, 255, 255));
		contentPane.add(lblNaslov, BorderLayout.NORTH);
		
		
	
		

	}

}
