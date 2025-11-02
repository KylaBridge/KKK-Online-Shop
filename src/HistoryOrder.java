import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.Insets;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class HistoryOrder extends JFrame{

    Controller controller;

    ImageIcon backgroundIcon;
    ImageIcon shopTitleIcon;
    ImageIcon exitButtonIcon;
    ImageIcon cartViewButtonIcon;
    
    JLabel backgroundLabel;
    JLabel shopTitleLabel;
    JLabel historyOrderLabel;
    JLabel orderTrackingLabel;

    JButton exitButton;
    JButton homeButton;
    JButton cartViewButton;

    JPanel historyOrderViewPort;
    JPanel OrderTrackingViewPort;

    JScrollPane historyOrderScrollPane;
    JScrollPane orderTrackingScrollPane;

    GridBagLayout hisG, orderG;
    GridBagConstraints hisGBC, orderGBC;
    int rows = 5;
    

    ItemModel itemModel;
    ArrayList<Item> items;
    ArrayList<Order> orders;
    ArrayList<ItemFrameView> itemCards;
    ArrayList<OrderTractView> orderCards;

    public HistoryOrder(){//Set up the display of the cart frame

        //Declares objects
        items = new ArrayList<Item>();
        orders = new ArrayList<Order>();
        itemModel = new ItemModel();
        itemCards = new ArrayList<ItemFrameView>();
        orderCards = new ArrayList<OrderTractView>();

        //frame customization
        setTitle("Order History");
        setSize(1050, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setResizable(false);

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

        historyOrderLabel = new JLabel("HISTORY ORDER");
        historyOrderLabel.setFont(new Font("Arial", Font.CENTER_BASELINE, 30));
        historyOrderLabel.setBounds(110, 125, 300, 100);
        add(historyOrderLabel);

        orderTrackingLabel = new JLabel("ORDER TRACKING");
        orderTrackingLabel.setFont(new Font("Arial", Font.CENTER_BASELINE, 30));
        orderTrackingLabel.setBounds(610, 125, 300, 100);
        add(orderTrackingLabel);

        // History button & Icon
        cartViewButtonIcon = new ImageIcon("res/cart.png");
        cartViewButton = new JButton(LoadIcon(cartViewButtonIcon, 40, 40));
        cartViewButton.setBounds(950, 90, 60, 60);
        cartViewButton.setBorder(null);
        cartViewButton.setOpaque(false);
        cartViewButton.setContentAreaFilled(false);
        add(cartViewButton);

        historyOrderViewPort = new JPanel();
        hisG = new GridBagLayout();
        hisGBC = new GridBagConstraints();
        hisGBC.insets = new Insets(10, 10, 10, 10);
        historyOrderViewPort.setLayout(hisG);

        historyOrderScrollPane = new JScrollPane(historyOrderViewPort,  JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        historyOrderScrollPane.setBounds(25, 225, 450, 550);
        historyOrderScrollPane.getVerticalScrollBar().setUnitIncrement(25);

        OrderTrackingViewPort= new JPanel();
        orderG = new GridBagLayout();
        orderGBC = new GridBagConstraints();
        orderGBC.insets = new Insets(10, 10, 10, 10);
        OrderTrackingViewPort.setLayout(orderG);

        orderTrackingScrollPane = new JScrollPane(OrderTrackingViewPort,  JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        orderTrackingScrollPane.setBounds(500, 225, 525, 550);
        orderTrackingScrollPane.getVerticalScrollBar().setUnitIncrement(25);

        add(orderTrackingScrollPane);
        add(historyOrderScrollPane);
        add(backgroundLabel);
    }

    public void setButtonListener(ActionListener listener, Controller controller){
        this.controller = controller;
        exitButton.addActionListener(listener);
        homeButton.addActionListener(listener);
        cartViewButton.addActionListener(listener);
    }
    
    public ImageIcon LoadIcon(ImageIcon imageIcon, int NEW_HEIGHT, int NEW_WIDTH){//Loads the image and resizes with with the given height and width
        Image image = imageIcon.getImage();
        Image newimg = image.getScaledInstance(NEW_WIDTH, NEW_HEIGHT,  java.awt.Image.SCALE_SMOOTH);
        return  new ImageIcon(newimg);
    }

    public void ReloadItems(){
        ReloadHistory();
        ReloadOrderTracts();
    }

    void ReloadOrderTracts(){
        removeAllOrderItemCards();
        orders = controller.loginModel.GetOrders();
        for (int i = 0; i < orders.size(); i++) {
            OrderTractView orderTract = new OrderTractView(orders.get(i), this);
            orderGBC.gridx = 0;
            orderGBC.gridy = i;
            OrderTrackingViewPort.add(orderTract, orderGBC);
            orderCards.add(orderTract);
            orderTract.CheckIfRecievable();
        }
        OrderTrackingViewPort.revalidate();
        OrderTrackingViewPort.repaint();
    }
    void ReloadHistory(){
        removeAllHistoryItemCards();
        ArrayList<String> itemNames = controller.loginModel.GetHistoryItems();
        ArrayList<String> temp = new ArrayList<String>();
        for (String string : itemNames) {
            if(!temp.contains(string)){
                items.add(itemModel.SearchItem(string));
                temp.add(string);
            }
        }
        for (int i=0; i <items.size(); i++){
            ItemFrameView item = new ItemFrameView(items.get(i), rows, this);
            item.catalogView = controller.catalogFrameView;
            hisGBC.gridx = i%2;
            hisGBC.gridy = i/2;
            itemCards.add(item);
            item.CustomerView();
            historyOrderViewPort.add(item, hisGBC);
        }
        historyOrderViewPort.revalidate();
        historyOrderViewPort.repaint();
    }

    public void removeAllHistoryItemCards(){
        for(int i = 0; i < itemCards.size(); i++) {
            items.clear();
            historyOrderViewPort.remove(itemCards.get(i));
        }
        
    }
    public void removeAllOrderItemCards(){
        for(int i = 0; i < orderCards.size(); i++) {
            orders.clear();
            OrderTrackingViewPort.remove(orderCards.get(i));
        }
        
    }
    public void ReciveOrder(String OrderUID){
        controller.loginModel.ReciveOrder(OrderUID);
        ReloadOrderTracts();
    }
}
