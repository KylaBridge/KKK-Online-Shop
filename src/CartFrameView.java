import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class CartFrameView extends JFrame {//Handles the frame of the user's cart

    ImageIcon backgroundIcon;
    ImageIcon shopTitleIcon;
    ImageIcon exitButtonIcon;
    ImageIcon historyOrderButtonIcon;
    
    JLabel backgroundLabel;
    JLabel shopTitleLabel;

    JPanel itemFramePanel;
    JScrollPane itemScrollPane;
    GridBagLayout g;
    GridBagConstraints gbc;
    
    JButton exitButton;
    JButton checkOut;
    JButton homeButton;
    JButton historyOrderButton;
    
    Color orangeCol = new Color(236, 143, 60);
    ArrayList<ItemFrameView> itemCards;//List of the items fram view

    Controller controller;
    RecieptPanelView recieptPanelView;
    JScrollPane recieptScrollPane;

    CheckOutPanelView checkOutPanel;

    int checkOutChoice;

    public CartFrameView(){//Set up the display of the cart frame
       
        //frame customization
        setTitle("Cart");
        setSize(1050, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setResizable(false);

        //declares the itemcard list
        itemCards = new ArrayList<>();

        //background image
        backgroundIcon= new ImageIcon("res/logInbackground.png");
        backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setSize(100, 800);
    
        //shop title
        shopTitleIcon = new ImageIcon("res/ShopTitleLogInPage-removebg-preview.png");
        shopTitleLabel = new JLabel();
        shopTitleLabel.setIcon(shopTitleIcon);
        shopTitleLabel.setBounds(1, 10, 550, 70);
        add(shopTitleLabel);

        //exit Button
        exitButtonIcon = new ImageIcon("res/exitButton-removebg-preview.png");
        exitButton = new JButton(exitButtonIcon );
        exitButton.setBounds(1000, 6, 23, 20);
        exitButton.setBorder(null);
        exitButton.setOpaque(false);
        exitButton.setContentAreaFilled(false);
        add(exitButton);

        //Home title
        homeButton = new JButton();
        homeButton.setIcon(LoadIcon(new ImageIcon("res/home.png"), 50, 50));
        homeButton.setBounds(25, 100, 50, 50);
        homeButton.setBorder(null);
        homeButton.setOpaque(false);
        homeButton.setContentAreaFilled(false);
        add(homeButton);

        // History button & Icon
        historyOrderButtonIcon = new ImageIcon("res/history.png");
        historyOrderButton = new JButton(LoadIcon(historyOrderButtonIcon, 40, 40));
        historyOrderButton.setBounds(950, 90, 60, 60);
        historyOrderButton.setBorder(null);
        historyOrderButton.setOpaque(false);
        historyOrderButton.setContentAreaFilled(false);
        add(historyOrderButton);

        //itemFramePanel
        itemFramePanel = new JPanel();
        g = new GridBagLayout();
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        itemFramePanel.setLayout(g);

        //itemScrollPane
        itemScrollPane = new JScrollPane(itemFramePanel,  JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        itemScrollPane.setBounds(25, 150, 550, 625);
        itemScrollPane.getVerticalScrollBar().setUnitIncrement(25);
        
        //recieptPanelView
        recieptPanelView = new RecieptPanelView(this);
        checkOutPanel = new CheckOutPanelView(recieptPanelView);

        //receiptScrollPane
        recieptScrollPane = new JScrollPane(recieptPanelView, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        recieptScrollPane.setBounds(600, 150, 425, 525);
        
        //checkOutButton
        checkOut = new JButton();
        checkOut.setIcon(LoadIcon(new ImageIcon("res/checkout.png"), 75, 75));
        checkOut.setBounds(600, 700, 425, 90);
        checkOut.setBorder(null);
        checkOut.setBackground(orangeCol);
        add(checkOut);
        
        add(recieptScrollPane);
        add(itemScrollPane);
        add(backgroundLabel);
    }

    public void setButtonListener(ActionListener listener, Controller controller) {//Sets all button listener and mouser hover methods
        this.controller = controller;
        exitButton.addActionListener(listener);
        homeButton.addActionListener(listener);
        checkOut.addActionListener(listener);
        historyOrderButton.addActionListener(listener);
    }

    private void removeCards(){//Removes the item frame view from the cart view (use when reloading the items)
        for(int i = 0; i < itemCards.size(); i++){
            itemFramePanel.remove(itemCards.get(i));
        }
        itemCards.clear();
    }


  public ArrayList<Item> CheckOut() {// responsible for checkOut function(total quantity)
     checkOutPanel.updateCheckoutView();
     checkOutPanel.nameTxtbox.setText(controller.loginModel.username);
     checkOutChoice = JOptionPane.showOptionDialog(this,checkOutPanel, "Check Out", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, null, null);
        if (checkOutChoice == JOptionPane.OK_OPTION && checkOutPanel.checkformValidity()) {
            String selectedPaymentMode = (String) checkOutPanel.modePaymentComboBox.getSelectedItem();
                
                if (selectedPaymentMode.equals("Credit/Debit Card") || selectedPaymentMode.equals("Mobile Wallet")) {
                   
                    JOptionPane.showMessageDialog(this, "Checkout successful");
              
                } else if (selectedPaymentMode.equals("COD")) {
                    JOptionPane.showMessageDialog(this, "Checkout successful\nPlease pay upon receiving the parcel");
                }

                // Add address and mobile information
                addCheckOutUserdata();

                ItemModel itemMod = new ItemModel();
                ArrayList<Item> recItems = new ArrayList<Item>();
                ArrayList<Integer> quanItems = new ArrayList<Integer>();
                for (RecieptItem recItem : recieptPanelView.recieptItems) {
                    recItems.add(itemMod.SearchItem(recItem.itemName));
                    quanItems.add(recItem.quantity);
                }
                for (int i = 0; i<recItems.size(); i++) {

                    itemMod.takeItemStock(recItems.get(i).name, quanItems.get(i));
                    controller.loginModel.AddtoOrderHistoy(recItems.get(i).name, quanItems.get(i), recItems.get(i).price, checkOutPanel.modePaymentComboBox.getSelectedItem().toString(), checkOutPanel.addressTxtbox.getText(), checkOutPanel.nameTxtbox.getText());
                }
                recieptPanelView.ClearReciept();
                ReloadItems();

                return recItems;
        }
        return null;

    }

        private void addCheckOutUserdata() {
            // Retrieve address and mobile information from the checkOutPanel and add it to the user's profile
            String address = checkOutPanel.getAddress();
            String mobile = checkOutPanel.getMobile();
            String name = checkOutPanel.getName();
            controller.loginModel.addAddressAndMobile(address, mobile, name);
        }


    public void ReloadItems(){//Reloads the items in order to be updated
        removeCards();
        controller.cartModel.GetItems();
        for(int i = 0; i<controller.cartModel.items.size(); i++){
            ItemFrameView item = new ItemFrameView(controller.cartModel.items.get(i), this, controller.cartModel.quantityList.get(i));
            gbc.gridx = i%2;
            gbc.gridy = i/2;
            itemCards.add(item);
            itemFramePanel.add(item, gbc);  
        }
        itemFramePanel.revalidate();
        itemFramePanel.repaint();
    }
    
    public ImageIcon LoadIcon(ImageIcon imageIcon, int NEW_HEIGHT, int NEW_WIDTH){//Loads the image and resizes with with the given height and width
        Image image = imageIcon.getImage();
        Image newimg = image.getScaledInstance(NEW_WIDTH, NEW_HEIGHT,  java.awt.Image.SCALE_SMOOTH);
        return  new ImageIcon(newimg);
    }
}
