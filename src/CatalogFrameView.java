import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.ItemListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class CatalogFrameView extends JFrame{//Frame class that Handles the display of items

    ImageIcon backgroundIcon;
    ImageIcon shopTitleIcon;
    ImageIcon exitButtonIcon;
    ImageIcon searchButtonIcon;
    ImageIcon cartButtonIcon;
    ImageIcon historyOrderButtonIcon;
    ImageIcon userSettingIcon;
    
    JLabel backgroundLabel;
    JLabel shopTitleLabel;

    JTextField searchTextField;

    JButton exitButton;
    JButton searchButton;
    JButton cartButton;
    JButton homeButton;
    JButton addItemButton;
    JButton historyOrderButton;
    JButton userSettingButton;

    JComboBox categoriesComboBox;

    JPanel viewPortJPanel;

    JScrollPane viewPortScrollPane;
    
    Color orangeCol = new Color(236, 143, 60);

    ItemModel itemModel;

    ArrayList<Item> items;
    ArrayList<ItemFrameView> itemCards;

    GridBagLayout g;
    GridBagConstraints gbc;
    int rows = 4;

    AddItemView addItem;

    boolean isAdmin = false;
    
    int addItemChoice, modifyItemChoice;
    String userFolderPath = "";

    Controller conHandler;//Gets the controller.java inorder to access the current user's cart.txt

    public CatalogFrameView(){//Default constructor in which to handle the display of the frame
        
        //Declares objects
        addItem = new AddItemView();
        itemModel = new ItemModel();
        itemCards = new ArrayList<ItemFrameView>();
        
        //background image
        backgroundIcon= new ImageIcon("res/logInbackground.png");
        backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setSize(100, 800);

        //frame customization
        setTitle("Online Shopping");
        setSize(1050, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setResizable(false);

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

        //Search TextField
        searchTextField = new JTextField();
        searchTextField.setBounds(100, 110, 230, 40);
        add(searchTextField);

        //Search Button
        searchButtonIcon = new ImageIcon("res/search-icon.png");
        searchButton = new JButton(LoadIcon(searchButtonIcon, 40, 40));
        searchButton.setBounds(330, 110, 40, 40);
        searchButton.setBorder(null);
        searchButton.setOpaque(false);
        searchButton.setContentAreaFilled(false);
        add(searchButton);

        //categoriesString & combobox
        String categoriesString[] = {"Categories", "Home", "Electronics", "Fashion", "Health & Beauty", "Groceries"};
        categoriesComboBox = new JComboBox<>(categoriesString);
        categoriesComboBox.setBounds(760, 110, 120, 40);
        categoriesComboBox.setBackground(orangeCol);
        add(categoriesComboBox);

        //cartButton && icon
        cartButtonIcon = new ImageIcon("res/cart.png");
        cartButton = new JButton(LoadIcon(cartButtonIcon, 40, 40));
        cartButton.setBounds(890, 100, 60, 60);
        cartButton.setBorder(null);
        cartButton.setOpaque(false);
        cartButton.setContentAreaFilled(false);
        add(cartButton);

        // History button & Icon
        historyOrderButtonIcon = new ImageIcon("res/history.png");
        historyOrderButton = new JButton(LoadIcon(historyOrderButtonIcon, 40, 40));
        historyOrderButton.setBounds(950, 100, 60, 60);
        historyOrderButton.setBorder(null);
        historyOrderButton.setOpaque(false);
        historyOrderButton.setContentAreaFilled(false);
        add(historyOrderButton);

        // userSettingIcon = new ImageIcon("res/usersettings.png");
        // userSettingButton = new JButton(LoadIcon(userSettingIcon, 40, 40));
        // userSettingButton.setBounds(950, 100, 60, 60);
        // userSettingButton.setBorder(null);
        // userSettingButton.setOpaque(false);
        // userSettingButton.setContentAreaFilled(false);
        // add(userSettingButton);

        //viewPortJPanel
        viewPortJPanel = new JPanel();
        g = new GridBagLayout();
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        viewPortJPanel.setLayout(g);

        //Reloads the items from the items.txt and displays is accourdingly with a grid bag layout
        ReloadItems();

        //AddItem
        addItemButton = new JButton("ADD ITEM");
        addItemButton.setPreferredSize(new Dimension(800/rows, 300));
        addItemButton.setBackground(orangeCol);
        addItemButton.setBorder(null);
        gbc.gridx = items.size()%rows;
        gbc.gridy = items.size()/rows;

        //viewPortScrollPane
        viewPortScrollPane = new JScrollPane(viewPortJPanel,  JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        viewPortScrollPane.setBounds(25, 175, 1000, 600);
        viewPortScrollPane.getVerticalScrollBar().setUnitIncrement(25);
        
        add(viewPortScrollPane);
        
        add(backgroundLabel);
    }

    public void AddNewItem(){//Handles adding item
        addItem.clearLabels();

        //variable that stores the addItem panel
        addItemChoice = JOptionPane.showOptionDialog(this, addItem, "Add Item", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, null, addItem);      
       
        //checks if the user pressed the OK button and checks the item validity
        if(addItemChoice == JOptionPane.OK_OPTION && itemModel.checkItemValidity(addItem.itemNameTxtbox.getText(), addItem.itemPriceTxtbox.getText())){
           
           //collects the user's input to store and add the item
           String itemName = addItem.itemNameTxtbox.getText();
           String itemPrice = addItem.itemPriceTxtbox.getText();
           String itemCategory = addItem.catergoryCombobox.getSelectedItem().toString();
           String itemStocks = addItem.itemStockTxtbox.getText();
           itemModel.addItem(addItem.SaveImg(), itemName, itemPrice, itemCategory, itemStocks);

           //updates the catalog view accordingly
           if(itemCategory.equals(categoriesComboBox.getSelectedItem().toString())){
            setCategory(itemCategory);
           }
           else{
            ReloadItems();
           }
        }
    }
    public void ModifyItem(Item item){//handles modification of items
        addItem.clearLabels();

        //display the item to be modified in the addItem panel
        addItem.SetAddItem(item);
        
        //variable that stores the addItem panel
        modifyItemChoice = JOptionPane.showOptionDialog(this, addItem, "Add Item", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, null, addItem);      
        if(!item.name.toLowerCase().equals(addItem.itemNameTxtbox.getText().toLowerCase())){//checks if the item name has been changed
            if(itemModel.CheckItemNameDuplicate(addItem.itemNameTxtbox.getText())){//checks if item name has duplicates
                return;
            }
        }

        //checks if the user pressed the OK button and checks the item validity
        if(modifyItemChoice == JOptionPane.OK_OPTION && itemModel.CheckNamePriceValidity(addItem.itemNameTxtbox.getText(), addItem.itemPriceTxtbox.getText())){
           
           ////collects the user's input to store and add the item
           String itemName = addItem.itemNameTxtbox.getText();
           String itemPrice = addItem.itemPriceTxtbox.getText();
           String itemCategory = addItem.catergoryCombobox.getSelectedItem().toString();
           String itemStocks = addItem.itemStockTxtbox.getText();

           //saves the modified item to the database
           if(addItem.buffered == null){
            itemModel.ModifyItem(item, addItem.SaveImg(item.imgPath), itemName, itemPrice, itemCategory, itemStocks);
           }else{
            addItem.RemoveImg(item.imgPath);
            itemModel.ModifyItem(item, addItem.SaveImg(), itemName, itemPrice, itemCategory, itemStocks);
           }

           //updates the catalog view accordingly
           if(itemCategory.equals(categoriesComboBox.getSelectedItem().toString())){
            setCategory(itemCategory);
           }
           else{
            ReloadItems();
           }
        }
    }
    public void DeleteItem(Item item){//handles modification of items
        addItem.clearLabels();

        //display the item to be modified in the addItem panel
        addItem.SetAddItem(item);
        
        //variable that stores the addItem panel
        modifyItemChoice = JOptionPane.showConfirmDialog(this, "Are you sure you want to DELETE "+item.name+"?", item.name+" deletion", JOptionPane.YES_NO_OPTION, JOptionPane.ERROR_MESSAGE);

        //checks if the user pressed the OK button and checks the item validity
        if(modifyItemChoice == JOptionPane.OK_OPTION){
           
            //Deletes the Item
           itemModel.DeleteItem(item);

           //updates the catalog view accordingly
           setCategory(categoriesComboBox.getSelectedItem().toString());
        }
    }
    public void setButtonListener(ActionListener listener) {//Sets all button listener and mouser hover methods
        exitButton.addActionListener(listener);
        homeButton.addActionListener(listener);
        addItemButton.addActionListener(listener);
        searchButton.addActionListener(listener);
        cartButton.addActionListener(listener);
        historyOrderButton.addActionListener(listener);
        
        addItem.setButtonListener(listener);

        addItemButton.addMouseListener(new java.awt.event.MouseAdapter() {//Sets the effect when button is hovered by cursor
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                addItemButton.setBackground(new Color(250, 184, 102));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                addItemButton.setBackground(orangeCol);
            }
        });
    }
    
    public void setCategory(String category) {//display items according to category
        removeAllItemCards();
        int itemAdded = 0;
        items = itemModel.getItems();//gets items from database

        //
        for (int i=0; i <items.size(); i++){
            ItemFrameView item = new ItemFrameView(items.get(i), rows, this);
            if(item.item.category.equals(category)  || category.equals("Categories")){
                gbc.gridx = itemAdded%rows;
                gbc.gridy = itemAdded/rows;
                itemAdded++;
                itemCards.add(item);
                if(isAdmin){
                    item.AdminView();
                }else{
                    item.CustomerView();
                }
                viewPortJPanel.add(item, gbc);
                
            }
        }
        if(isAdmin){
            MoveAddItem(itemAdded);
        }
        viewPortJPanel.revalidate();
        viewPortJPanel.repaint();
        
    }
    public void ReloadItems(){
        removeAllItemCards();
        categoriesComboBox.setSelectedIndex(0);
        items = itemModel.getItems();
        for (int i=0; i <items.size(); i++){
            ItemFrameView item = new ItemFrameView(items.get(i), rows, this);
            gbc.gridx = i%rows;
            gbc.gridy = i/rows;
            itemCards.add(item);
            if(isAdmin){
                item.AdminView();
            }else{
                item.CustomerView();
            }
            viewPortJPanel.add(item, gbc);
        }
        if(isAdmin){
            MoveAddItem(items.size());
        }
        viewPortJPanel.revalidate();
        viewPortJPanel.repaint();
    }
    
    public void MoveAddItem(int itemNum){
        viewPortJPanel.remove(addItemButton);
        gbc.gridx = itemNum%rows;
        gbc.gridy = itemNum/rows;
        viewPortJPanel.add(addItemButton, gbc);
    }
    
    public void removeAllItemCards(){
        for(int i = 0; i < itemCards.size(); i++) {
            viewPortJPanel.remove(itemCards.get(i));
        }
        
    }
    public ImageIcon LoadIcon(ImageIcon imageIcon, int NEW_HEIGHT, int NEW_WIDTH){
        Image image = imageIcon.getImage();
        Image newimg = image.getScaledInstance(NEW_WIDTH, NEW_HEIGHT,  java.awt.Image.SCALE_SMOOTH);
        return new ImageIcon(newimg); 
    }
    public void AdminView(){
        isAdmin = true;
        viewPortJPanel.add(addItemButton, gbc);
        cartButton.setVisible(false);
        historyOrderButton.setVisible(false);
       // userSettingButton.setVisible(true);
        ReloadItems();
    }
    public void CustomerView(){
        isAdmin = false;
        if(addItemButton.getParent() == viewPortJPanel){
            viewPortJPanel.remove(addItemButton);
        }
        cartButton.setVisible(true);
        historyOrderButton.setVisible(true);
       // userSettingButton.setVisible(false);
        ReloadItems();
    }
    
    public void AddtoCart(String Item, int quantity){
        conHandler.loginModel.AddToCart(Item, quantity);
    }
    
    public void takeItemStock(String name, int stockTaken) {
        itemModel.takeItemStock(name, stockTaken);
    }
    
    
    public void setItemListener(ItemListener listener, Controller conHandler) {
        categoriesComboBox.addItemListener(listener);
        this.conHandler = conHandler;
    }

    public void searchItem(){
        String searchString = searchTextField.getText();
        removeAllItemCards();
        int itemAdded = 0;
        items = itemModel.getItems();//gets items from database

        for (int i=0; i <items.size(); i++){
            ItemFrameView item = new ItemFrameView(items.get(i), rows, this);
            if(item.item.name.toLowerCase().contains(searchString.toLowerCase())){
                gbc.gridx = itemAdded%rows;
                gbc.gridy = itemAdded/rows;
                itemAdded++;
                itemCards.add(item);
                if(isAdmin){
                    item.AdminView();
                }else{
                    item.CustomerView();
                }
                viewPortJPanel.add(item, gbc);
                
            }
        }
        if(isAdmin){
            MoveAddItem(itemAdded);
        }
        viewPortJPanel.revalidate();
        viewPortJPanel.repaint();
    }
}
