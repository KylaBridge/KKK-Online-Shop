import java.util.ArrayList;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class RecieptPanelView extends JPanel{

    ArrayList<RecieptItem> recieptItems;
    ArrayList<JButton> recieptNameLabels;
    ArrayList<JButton> recieptQuantityLabels;
    ArrayList<JButton> recieptPriceLabels;
    CartFrameView cartFrameView;
    String username = "";

    GridBagLayout g = new GridBagLayout();
    GridBagConstraints gbc = new GridBagConstraints();

    public RecieptPanelView(CartFrameView cartFrameView){
        this.cartFrameView = cartFrameView;
        recieptItems = new ArrayList<RecieptItem>();
        recieptNameLabels = new ArrayList<JButton>();
        recieptQuantityLabels = new ArrayList<JButton>();
        recieptPriceLabels = new ArrayList<JButton>();
        ReDisplayItems();
        setLayout(g);
    }

    public void AddRecieptItem(Item item, int quantity){//adds item into reciept
        if(!CheckItemIsInReciept(item)){
            String itemPrice = item.price.replace(" ", "");
            itemPrice = itemPrice.replace(",", "");
            recieptItems.add(new RecieptItem(item.name, quantity, Integer.valueOf(itemPrice)));
            ReDisplayItems();
        }
    }

    public void ClearReciept(){//removes all items into reciept
        recieptItems.clear();
        ReDisplayItems();
    }

    public void ClearView(){//removes only display
        recieptNameLabels.clear();
        recieptQuantityLabels.clear();
        recieptPriceLabels.clear();
        removeAll();
    }

    public boolean CheckItemIsInReciept(Item item){ //Check if item is already inreciept(to avoid duplication)
        for (RecieptItem recieptItem : recieptItems) {
            if(recieptItem.itemName.equals(item.name)){
                return true;
            }
        }
        return false;
    }

    public boolean RemoveItemInReciept(Item item){
        for (int i = 0; i < recieptItems.size(); i++) {
            if(recieptItems.get(i).itemName.equals(item.name)){
                recieptNameLabels.remove(recieptNameLabels.get(i));
                recieptQuantityLabels.remove(recieptQuantityLabels.get(i));
                recieptPriceLabels.remove(recieptPriceLabels.get(i));
                recieptItems.remove(recieptItems.get(i));
                ReDisplayItems();
                return true;
            }
        }
        return false;
    }

    public void ModifyQuantity(Item item, int newQuantity){
        int index = GetItemIndex(item.name);
        if(index < 0){
            return;
        }
        recieptItems.get(index).quantity = newQuantity;
        ReDisplayItems();
    }

    public void ReDisplayItems(){

        ClearView();
        if(recieptItems.size()==0){
            revalidate();
            repaint();
            return;
        }

        JLabel IntroReciept = new JLabel("***********************************************************************************");
        gbc.gridwidth = 6;
        gbc.gridheight = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(IntroReciept, gbc);

        JButton itemNameLabel = new JButton("Item Name");
        itemNameLabel.setHorizontalAlignment(SwingConstants.LEFT);
        itemNameLabel.setPreferredSize(new Dimension(200, 25));
        itemNameLabel.setBackground(Color.white);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 3;
        gbc.gridheight = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(itemNameLabel, gbc);

        JButton itemQuanLabel = new JButton("Quantity");
        itemQuanLabel.setHorizontalAlignment(SwingConstants.CENTER);
        itemQuanLabel.setBackground(Color.white);
        itemQuanLabel.setPreferredSize(new Dimension(100, 25));
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.gridx = 3;
        gbc.gridy = 1;
        add(itemQuanLabel, gbc);

        JButton itemPriceLabel = new JButton("Price");
        itemPriceLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        itemPriceLabel.setBackground(Color.white);
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.gridx = 4;
        gbc.gridy = 1;
        add(itemPriceLabel, gbc);


        for(int i = 0; i < recieptItems.size(); i++){
            JButton itemNem = new JButton(recieptItems.get(i).itemName);
            itemNem.setHorizontalAlignment(SwingConstants.LEFT);
            itemNem.setBackground(Color.CYAN);
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.gridwidth = 3;
            gbc.gridheight = 1;
            gbc.gridx = 0;
            gbc.gridy = i+2;
            add(itemNem, gbc);
            recieptNameLabels.add(itemNem);

            JButton itemQuan = new JButton(recieptItems.get(i).quantity+"");
            itemQuan.setHorizontalAlignment(SwingConstants.CENTER);
            itemQuan.setBackground(Color.green);
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.gridwidth = 1;
            gbc.gridheight = 1;
            gbc.gridx = 3;
            gbc.gridy = i+2;
            add(itemQuan, gbc);
            recieptQuantityLabels.add(itemQuan);

            JButton itemPrice = new JButton(recieptItems.get(i).quantity*recieptItems.get(i).price+"");
            itemPrice.setHorizontalAlignment(SwingConstants.RIGHT);
            itemPrice.setBackground(Color.yellow);
            gbc.gridwidth = 2;
            gbc.gridheight = 1;
            gbc.gridx = 4;
            gbc.gridy = i+2;
            add(itemPrice, gbc);
            recieptPriceLabels.add(itemPrice);
        }

        JButton totalNameLabel = new JButton("Total:");
        totalNameLabel.setHorizontalAlignment(SwingConstants.LEFT);
        totalNameLabel.setPreferredSize(new Dimension(200, 25));
        totalNameLabel.setBackground(Color.white);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 3;
        gbc.gridheight = 1;
        gbc.gridx = 0;
        gbc.gridy = recieptItems.size()+2;
        add(totalNameLabel, gbc);

        JButton totalQuanLabel = new JButton(TotalQuantity()+"");
        totalQuanLabel.setHorizontalAlignment(SwingConstants.CENTER);
        totalQuanLabel.setBackground(Color.white);
        totalQuanLabel.setPreferredSize(new Dimension(100, 25));
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.gridx = 3;
        gbc.gridy = recieptItems.size()+2;
        add(totalQuanLabel, gbc);

        JButton totalPriceLabel = new JButton(TotalPrice()+"");
        totalPriceLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        totalPriceLabel.setBackground(Color.white);
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.gridx = 4;
        gbc.gridy = recieptItems.size()+2;
        add(totalPriceLabel, gbc);

        
        revalidate();
        repaint();
    }

    public int TotalQuantity(){
        int total = 0;
        for (JButton quans : recieptQuantityLabels) {
            total+= Integer.valueOf(quans.getText());
        }
        return total;
    }
    public int TotalPrice(){
        int total = 0;
        for (JButton price : recieptPriceLabels) {
            total+= Integer.valueOf(price.getText());
        }
        return total;
    }

    public Integer GetItemIndex(String itemName){
        for (int i = 0; i < recieptNameLabels.size(); i++){
            if(recieptNameLabels.get(i).getText().equals(itemName)){
                return i;
            }
        }
        return -1;
    }
}
