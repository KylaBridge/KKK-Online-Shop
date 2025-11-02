import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class ItemFrameView extends JPanel {

    JCheckBox checkoutBox;

    ImageIcon deleteIcon;

    JButton modifyButton;
    JButton addToCartButton;
    JButton addButton;
    JButton addStockButton;
    JButton removeButton;
    JButton removeStockButton;
    JButton deleteButton;
    JButton removeToCartButton;
    JButton outofStockLabel;

    JLabel priceLabel;
    JLabel title;
    JLabel picContainer;
    JLabel piclabel;

    JTextField quantityLabel;

    ImageIcon img = new ImageIcon();

    Item item;

    int imgHeight = 200;
    int imgWidth = 200;
    int currStockTaken = 0;

    GridBagLayout g = new GridBagLayout();
    GridBagConstraints gbc = new GridBagConstraints();

    Color orangeCol = new Color(236, 143, 60);

    ButtonListener btnlistener;
    CheckBoxListener chkbxListener;
    CatalogFrameView catalogView;
    HistoryOrder historyOrderView;
    CartFrameView cartView;

    public ItemFrameView(int numRows, CatalogFrameView catalogView){
        this.catalogView = catalogView;
        item = new Item();
        img = LoadIcon(new ImageIcon("res/itemIMG/item.png"), imgHeight, imgWidth);
        PrepItemCatalogView();
    }
    public ItemFrameView(Item item, int numRows, HistoryOrder historyOrderView){
        ComputeImgSize(numRows);
        this.historyOrderView = historyOrderView;
        this.item = new Item(item.imgPath, item.name, item.price, item.category, item.stock);
        if(img == null){
            img = LoadIcon(new ImageIcon("res/itemIMG/item.png"), imgHeight, imgWidth);
        }
        else{
            img = LoadIcon(new ImageIcon(item.imgPath), imgHeight, imgWidth);
        }
        PrepItemCatalogView();
    }
    public ItemFrameView(Item item, int numRows, CatalogFrameView catalogView){
        ComputeImgSize(numRows);
        this.catalogView = catalogView;
        this.item = new Item(item.imgPath, item.name, item.price, item.category, item.stock);
        if(img == null){
            img = LoadIcon(new ImageIcon("res/itemIMG/item.png"), imgHeight, imgWidth);
        }
        else{
            img = LoadIcon(new ImageIcon(item.imgPath), imgHeight, imgWidth);
        }
        PrepItemCatalogView();
    }
    public ItemFrameView(Item item){
        this.item = item;
        PrepItemCatalogView();
    }
    public ItemFrameView(Item item, CartFrameView cartView, int stockTaken){
        this.cartView = cartView;
        currStockTaken = stockTaken;
        this.item = item;
        imgHeight = 220;
        imgWidth = 220;
        img = LoadIcon(new ImageIcon(item.imgPath), imgHeight, imgWidth);
        PrepItemCartView();
    }
    public void ComputeImgSize(int numRows){
        int frameLen = numRows * 40;
        imgHeight = (1000 - frameLen)/numRows;
        imgWidth = imgHeight;
    }
    public void PrepItemCartView(){

        g = new GridBagLayout();
        gbc = new GridBagConstraints();
        //gbc.insets = new Insets(10, 10, 10, 10);
        setLayout(g);
        
        setBackground(Color.decode("#b3b081"));
        btnlistener = new ButtonListener();
        chkbxListener = new CheckBoxListener();

        piclabel = new JLabel(img);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 5;
        gbc.gridwidth = 5;
        gbc.anchor = GridBagConstraints.LINE_START;
        add(piclabel, gbc);
        
        title = new JLabel(item.name);
        title.setPreferredSize(new Dimension(imgWidth, 30));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridheight = 1;
        gbc.gridwidth = 5;
        add(title, gbc);
        
        priceLabel = new JLabel("\u20B1" + item.price);
        priceLabel.setPreferredSize(new Dimension(imgWidth, 30));
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridheight = 1;
        gbc.gridwidth = 5;
        add(priceLabel, gbc);
        
        checkoutBox = new JCheckBox("Check Out!");
        checkoutBox.setBackground(orangeCol);
        checkoutBox.addItemListener(chkbxListener);

        outofStockLabel = new JButton("Sold out!");
        outofStockLabel.setBackground(orangeCol);
        outofStockLabel.setPreferredSize(new Dimension(imgWidth, 30));
        
        addStockButton = new JButton();
        addStockButton.setIcon(LoadIcon(new ImageIcon("res/add.png"), 30, 30));
        addStockButton.setBackground(orangeCol);
        addStockButton.setPreferredSize(new Dimension((imgWidth/5), 30));
        addStockButton.addActionListener(btnlistener);
       

        quantityLabel = new JTextField(currStockTaken + "/" + item.stock, SwingConstants.CENTER);
        quantityLabel.setBackground(Color.decode("#fffcd0"));
        quantityLabel.addFocusListener(new FocusListener() {

           @Override
           public void focusGained(FocusEvent e) {
               String[] splitted = quantityLabel.getText().split("/", 2);
               quantityLabel.setText(currStockTaken+"");
           }

           @Override
           public void focusLost(FocusEvent e) {
               String[] splitted = quantityLabel.getText().split("/", 2);
               if(splitted[0].matches("[0-9]+")){
                   currStockTaken = Integer.valueOf(splitted[0]);
               }
               if(currStockTaken > Integer.valueOf(item.stock)){
                   currStockTaken = Integer.valueOf(item.stock);
               }
               if(currStockTaken < 1){
                currStockTaken = 1;
               }
                quantityLabel.setText(currStockTaken+"/"+item.stock);
                cartView.recieptPanelView.ModifyQuantity(item, currStockTaken);
           }
           
        });
        quantityLabel.setPreferredSize(new Dimension((imgWidth/5), 30));

        removeStockButton = new JButton();
        removeStockButton.setIcon(LoadIcon(new ImageIcon("res/remove.png"), 30, 30));
        removeStockButton.setBackground(orangeCol);
        removeStockButton.setPreferredSize(new Dimension((imgWidth/5), 30));
        removeStockButton.addActionListener(btnlistener);


         addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                setBackground(Color.decode("#fffcd0"));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                setBackground(Color.decode("#b3b081"));
            }
        });

        removeToCartButton = new JButton("Remove to Cart");
        removeToCartButton.setBackground(Color.red);
        removeToCartButton.addActionListener(btnlistener);

        CartView();
    }

    public void PrepItemCatalogView(){
        g = new GridBagLayout();
        gbc = new GridBagConstraints();
        //gbc.insets = new Insets(10, 10, 10, 10);
        setLayout(g);
        
        setBackground(Color.decode("#b3b081"));
        //Color.decode("#fffcd0"); ------------- color when hovering is implemented
        btnlistener = new ButtonListener();

        piclabel = new JLabel(img);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 5;
        gbc.gridwidth = 5;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        add(piclabel, gbc);

        title = new JLabel(item.name);
        title.setPreferredSize(new Dimension(imgWidth, 30));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridheight = 1;
        gbc.gridwidth = 5;
        add(title, gbc);

        priceLabel = new JLabel("\u20B1" + item.price);
        priceLabel.setPreferredSize(new Dimension(imgWidth, 30));
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridheight = 1;
        gbc.gridwidth = 5;
        add(priceLabel, gbc);

         modifyButton = new JButton("MODIFY ITEM");
         modifyButton.setBackground(orangeCol);
         modifyButton.addActionListener(btnlistener);

         deleteIcon = LoadIcon(new ImageIcon("res/bin.png"),25, 25);
         deleteButton = new JButton(deleteIcon);
         deleteButton.setBackground(orangeCol);
         deleteButton.addActionListener(btnlistener);

         outofStockLabel = new JButton("Sold out!");
         outofStockLabel.setBackground(orangeCol);
         outofStockLabel.setPreferredSize(new Dimension(imgWidth, 30));

        //add to cart button
         addToCartButton = new JButton();
         addToCartButton.setIcon(LoadIcon(new ImageIcon("res/addToCartButton.PNG"), 30, 30));
         addToCartButton.setBackground(orangeCol);
         addToCartButton.setPreferredSize(new Dimension((imgWidth/5)*2, 30));
         addToCartButton.addActionListener(btnlistener);

         addButton = new JButton();
         addButton.setIcon(LoadIcon(new ImageIcon("res/add.png"), 30, 30));
         addButton.setBackground(orangeCol);
         addButton.setPreferredSize(new Dimension((imgWidth/5), 30));
         addButton.addActionListener(btnlistener);
        

         quantityLabel = new JTextField(currStockTaken + "/" + item.stock, SwingConstants.CENTER);
         quantityLabel.setHorizontalAlignment(JTextField.CENTER);
         quantityLabel.setBorder(null);
         quantityLabel.setBackground(orangeCol);
         quantityLabel.addFocusListener(new FocusListener() {

            @Override
            public void focusGained(FocusEvent e) {
                String[] splitted = quantityLabel.getText().split("/", 2);
                quantityLabel.setText(currStockTaken+"");
            }

            @Override
            public void focusLost(FocusEvent e) {
                String[] splitted = quantityLabel.getText().split("/", 2);
                if(splitted[0].matches("[0-9]+")){
                    currStockTaken = Integer.valueOf(splitted[0]);
                }
                if(currStockTaken > Integer.valueOf(item.stock)){
                    currStockTaken = Integer.valueOf(item.stock);
                }
               if(currStockTaken < 0){
                currStockTaken = 0;
               }
                quantityLabel.setText(currStockTaken+"/"+item.stock);
            }
            
         });
         quantityLabel.setPreferredSize(new Dimension((imgWidth/5), 30));

         removeButton = new JButton();
         removeButton.setIcon(LoadIcon(new ImageIcon("res/remove.png"), 30, 30));
         removeButton.setBackground(orangeCol);
         removeButton.setPreferredSize(new Dimension((imgWidth/5), 30));
         removeButton.addActionListener(btnlistener);

         addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                setBackground(Color.decode("#fffcd0"));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                setBackground(Color.decode("#b3b081"));
            }
        });
    }
    public void AdminView(){
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridheight = 1;
        gbc.gridwidth = 2;
        add(modifyButton, gbc);

        gbc.gridx = 4;
        gbc.gridy = 7;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(deleteButton, gbc);
    }

    public void CartView(){
        if(item.stock.equals("0")){
            gbc.gridx = 0;
            gbc.gridy = 7;
            gbc.gridheight = 1;
            gbc.gridwidth = 5;
            add(outofStockLabel, gbc);
        }
        else{
            gbc.gridx = 0;
            gbc.gridy = 7;
            gbc.gridwidth = 2;
            gbc.gridheight = 1;
            add(checkoutBox, gbc);
            gbc.gridx = 2;
            gbc.gridy = 7;
            gbc.gridheight = 1;
            gbc.gridwidth = 1;
            add(addStockButton, gbc);
            gbc.gridx = 3;
            gbc.gridy = 7;
            gbc.gridheight = 1;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.CENTER;
            add(quantityLabel, gbc);
            gbc.gridx = 4;
            gbc.gridy = 7;
            gbc.gridheight = 1;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.LINE_END;
            add(removeStockButton, gbc);
        }
        gbc.insets = new Insets(10, 0, 0, 0);
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridheight = 1;
        gbc.gridwidth = 5;
        gbc.anchor = GridBagConstraints.CENTER;
        add(removeToCartButton, gbc);
        
    }

    public void CustomerView(){
        if(item.stock.equals("0")){
            gbc.gridx = 0;
            gbc.gridy = 7;
            gbc.gridheight = 1;
            gbc.gridwidth = 5;
            add(outofStockLabel, gbc);
        }
        else{
            gbc.weighty = 1.0;
            gbc.gridx = 0;
            gbc.gridy = 7;
            gbc.gridheight = 1;
            gbc.gridwidth = 2;
            add(addToCartButton, gbc);
            gbc.gridx = 2;
            gbc.gridy = 7;
            gbc.gridheight = 1;
            gbc.gridwidth = 1;
            add(addButton, gbc);
            gbc.gridx = 3;
            gbc.gridy = 7;
            gbc.gridheight = 1;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.CENTER;
            add(quantityLabel, gbc);
            gbc.gridx = 4;
            gbc.gridy = 7;
            gbc.gridheight = 1;
            gbc.gridwidth = 1;
            gbc.anchor = GridBagConstraints.LINE_END;
            add(removeButton, gbc);
        }
    }

    public ImageIcon LoadIcon(ImageIcon imageIcon, int NEW_HEIGHT, int NEW_WIDTH){
        Image image = imageIcon.getImage();
        Image newimg = image.getScaledInstance(NEW_WIDTH, NEW_HEIGHT,  java.awt.Image.SCALE_SMOOTH);
        return  new ImageIcon(newimg);
    }

    public void ReloadQuantityLabel(){
        quantityLabel.setText(currStockTaken + "/" + item.stock);
    }
    public void ModifyItem(){
        catalogView.ModifyItem(item);
    }
    public void DeleteItem(){
        catalogView.DeleteItem(item);
    }
    public void AddToCart(){
        catalogView.AddtoCart(item.name, currStockTaken);
    }

    public class ButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            if(e.getSource() == addButton){
                if(currStockTaken < Integer.valueOf(item.stock)){
                    currStockTaken++;
                }
                ReloadQuantityLabel();
            }else if (e.getSource() == removeButton){
                if(currStockTaken > 0){
                    currStockTaken--;
                }
                ReloadQuantityLabel();
            }else if (e.getSource() == addStockButton){
                if(currStockTaken < Integer.valueOf(item.stock)){
                    currStockTaken++;
                }
                ReloadQuantityLabel();
                cartView.recieptPanelView.ModifyQuantity(item, currStockTaken);
            }else if (e.getSource() == removeStockButton){
                if(currStockTaken > 1){
                    currStockTaken--;
                }
                ReloadQuantityLabel();
                cartView.recieptPanelView.ModifyQuantity(item, currStockTaken);
            }else if(e.getSource() == addToCartButton){
                if(currStockTaken == 0){
                    return;
                }
                AddToCart();
            }else if(e.getSource() == modifyButton){
                ModifyItem();
            }else if(e.getSource() == deleteButton){
                DeleteItem();
            }else if(e.getSource() == removeToCartButton){
                cartView.controller.cartModel.RemoveToCart(item);
                cartView.ReloadItems();
            }
        }
    }

    public class CheckBoxListener implements ItemListener{

        @Override
        public void itemStateChanged(ItemEvent e) {
           if(e.getSource() == checkoutBox){
            if(e.getStateChange() == ItemEvent.SELECTED) {//checkbox has been selected
                cartView.recieptPanelView.AddRecieptItem(item, currStockTaken);
            } else {//checkbox has been deselected
                cartView.recieptPanelView.RemoveItemInReciept(item);
            };
           }
        }
        
    }
}


