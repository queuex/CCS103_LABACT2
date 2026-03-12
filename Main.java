package main;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;


public class Main extends JFrame {
	private JPanel contentPane;
	
	//Data
	private String[] categories = {"Main Cource", "Rice Meals", "Snacks", "Drinks", "Desserts" ,"Optional Add-ons"};
	private String[][] categoryItems = {
			{"Burger", "CheeseBurger", "Fried Chicken Meal", "Spaghetti", "Hotdog Sandwich", "Chicken Sandwich"},
			{"Chicken Adobo with Rice", "Pork BBQ with Rice", "Beef Tapa with Rice", "Fried Chicken with Rice", "Longganisa with Rice"},
			{"French Fries", "Nachos", "Onion Rings", "Siomai", "Lumpiang Shanghai"},
			{"Coke", "Sprite", "Iced Tea", "Lemonade", "Bottled water", "Milk tea"},
			{"Ice Cream", "Halo-Halo", "Chocolate Cake", "Mango Float", "Donut"},
			{"Extra Rice", "Extra Cheese", "Extra Sauce", "Upgrade to Large Drink"}
	};
	
	private int[][] categoryItemPrices = {
			{25, 45, 50, 25, 25, 45},
			{50, 50, 75, 65, 50},
			{25, 25, 25, 25, 25},
			{25, 25, 25, 25, 15,39},
			{25, 20, 50, 45, 25},
			{12, 10, 10, 15}
	};
	
	//Item menu components stored in Jagged array
	JCheckBox[][] chkItems = new JCheckBox[6][];
	JTextField[][] tfItemQty = new JTextField[6][];
	
	public static void main(String[] args) {
		Main frame = new Main();
		frame.setVisible(true);
	}
	
	public Main() {
		this.setTitle("XYZ Menu Ordering System");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setMinimumSize(new Dimension(600, 800));
		this.setLocationRelativeTo(null);
		contentPane = new JPanel(new BorderLayout()); this.setContentPane(contentPane);
		
		//HEADER TITLE
		JPanel pnlTitle = new JPanel(); pnlTitle.setBackground(Color.gray); JLabel lblTitle;
		lblTitle = new JLabel("XYZ MENU ORDERING SYSTEM", JLabel.CENTER); lblTitle.setForeground(Color.white);
		pnlTitle.add(lblTitle);
		contentPane.add(pnlTitle, BorderLayout.NORTH);
		
		//BODY
		JPanel pnlBody = new JPanel(new GridLayout(2, 1, 0, 20)); pnlBody.setBorder(new EmptyBorder(10, 10, 10, 10)); pnlBody.setBackground(Color.DARK_GRAY);
		
		JPanel pnlMenu = new JPanel(new GridLayout(3, 2, 10, 10)); pnlMenu.setBackground(Color.darkGray);
		pnlBody.add(pnlMenu);
		
		//Summary
		JPanel pnlSummary = new JPanel(new BorderLayout()), pnlSummaryCenter = new JPanel(new BorderLayout()), pnlSummaryBottom = new JPanel(new BorderLayout());
		JLabel lblSummary = new JLabel("SUMMARRY", JLabel.CENTER); lblSummary.setForeground(Color.white);
		pnlBody.add(pnlSummary); pnlSummary.add(lblSummary, BorderLayout.NORTH); pnlSummary.setBackground(Color.DARK_GRAY);
		
		//Receipt (TextArea)
		JTextArea txtSummary = new JTextArea();
		pnlSummary.add(pnlSummaryCenter, BorderLayout.CENTER); pnlSummaryCenter.setBackground(Color.darkGray); pnlSummaryCenter.setBorder(new EmptyBorder(10, 50, 10, 50));
		pnlSummaryCenter.add(txtSummary); txtSummary.setEditable(false); txtSummary.setBorder(new EmptyBorder(5, 5, 5, 5));
		txtSummary.append("DATE: 01/03/26");
		
		//Discounts box and Buttons
		pnlSummary.add(pnlSummaryBottom, BorderLayout.SOUTH);
		JPanel pnlDiscount = new JPanel(), pnlButtons = new JPanel();
		JButton btnCompute= new JButton("COMPUTE TOTAL"), btnConfirm = new JButton("PLACE ORDER"), btnClear = new JButton("CLEAR");
		
		JCheckBox chkStudent = new JCheckBox("Student (10%)"), chkSenior = new JCheckBox("Senior (20%)");
		ButtonGroup discountGroup = new ButtonGroup(); discountGroup.add(chkStudent); discountGroup.add(chkSenior);
		
		pnlSummaryBottom.add(pnlDiscount, BorderLayout.NORTH); pnlSummaryBottom.add(pnlButtons, BorderLayout.SOUTH); pnlButtons.setBorder(new EmptyBorder(10, 5, 10, 5));
		pnlDiscount.add(new JLabel("DISCOUNT:")); pnlDiscount.add(chkStudent); pnlDiscount.add(chkSenior);
		pnlButtons.add(btnCompute); pnlButtons.add(btnConfirm); pnlButtons.add(btnClear);
		
		btnCompute.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int sum = 0;
				for(int i = 0; i < categories.length; i++) {
					for(int j = 0; j < categoryItems[i].length; j++) {
						if(tfItemQty[i][j].isEnabled()) {
							sum+=Integer.valueOf(tfItemQty[i][j].getText());
							
							txtSummary.append("\n"+categoryItems[i][j]+" "+categoryItemPrices[i][j]+" "+tfItemQty[i][j].getText());
						}
					}
				}
				
				
			}
		});
		

		//ScrollPAne
		JScrollPane scrollPane = new JScrollPane(pnlBody, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		contentPane.add(scrollPane, BorderLayout.CENTER);
		
		for(int i = 0; i < categories.length; i++) {
			JPanel pnlCategory = new JPanel(new BorderLayout()), pnlHeader = new JPanel();
			pnlCategory.setPreferredSize(new Dimension(0, 180));
			JLabel lblCategory = new JLabel(categories[i], JLabel.CENTER);
			pnlHeader.setBackground(Color.pink); pnlHeader.add(lblCategory);
			pnlCategory.add(pnlHeader, BorderLayout.NORTH); pnlMenu.add(pnlCategory);
			
			JPanel pnlList = new JPanel(new GridLayout(7, 1, 2, 2)); pnlCategory.add(pnlList, BorderLayout.CENTER); pnlList.setBorder(new EmptyBorder(5, 10, 5, 10));
			
			chkItems[i] = new JCheckBox[categoryItems.length];
			tfItemQty[i] = new JTextField[categoryItems.length];
			
			
			for(int j = -1; j < categoryItems[i].length; j++) {
				if(j==-1) {
					JPanel header= new JPanel(new BorderLayout()), attr = new JPanel(new GridLayout(1, 2, 0, 5));
					header.add(new JLabel("ITEMS"), BorderLayout.WEST); header.add(attr, BorderLayout.EAST);
					attr.add(new JLabel("QTY")); attr.add(new JLabel("PRICE"));
					pnlList.add(header);
					continue;
				}
				JPanel pnlItem = new JPanel(new BorderLayout()); pnlList.add(pnlItem);
				chkItems[i][j] = new JCheckBox(categoryItems[i][j]);
				tfItemQty[i][j] = new JTextField(1);
				pnlItem.add(chkItems[i][j], BorderLayout.WEST);
				JPanel pnlQty = new JPanel(new GridLayout(1, 2, 10, 5)); pnlQty.setBorder(new EmptyBorder(0,0,0,5));
				pnlItem.add(pnlQty, BorderLayout.EAST);
				pnlQty.add(tfItemQty[i][j]); tfItemQty[i][j].disable();
				pnlQty.add(new JLabel("P"+categoryItemPrices[i][j]));
				
				int indexI=i, indexJ=j; //index to fix error
				chkItems[i][j].addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						if(chkItems[indexI][indexJ].isSelected()) {
							tfItemQty[indexI][indexJ].setEnabled(true);
							tfItemQty[indexI][indexJ].setText("1");
						} else {
							tfItemQty[indexI][indexJ].setEnabled(false);
							tfItemQty[indexI][indexJ].setText("");
						}
						
					}
				});
				
			}
									
		}
		
	}

}
