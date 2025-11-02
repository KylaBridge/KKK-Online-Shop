import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class OrderTractView extends JPanel{

    Order order;
    
    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
    
    GridBagLayout g = new GridBagLayout();
    GridBagConstraints gbc = new GridBagConstraints();

    JButton itemNameLabel;
    JButton priceLabel;
    JButton quantityLabel;
    JButton arrvalDateLabel;
    JButton recieveButton;
    JButton paymentMode;
    JButton reciever;
    JButton address;

    HistoryOrder historyOrder;

    public OrderTractView(){
        order = new Order();
        SetUpView();
    }

    public OrderTractView(Order order, HistoryOrder historyOrder){
        this.order = order;
        this.historyOrder = historyOrder;
        SetUpView();
    }

    public void SetUpView(){
        setBackground(Color.decode("#b3b081"));
        setLayout(g);

        itemNameLabel = new JButton("  "+order.itemName);
        itemNameLabel.setHorizontalAlignment(SwingConstants.LEFT);
        itemNameLabel.setBackground(Color.cyan);
        itemNameLabel.setPreferredSize(new Dimension(475, 25));
        itemNameLabel.setBorder(null);
        itemNameLabel.setOpaque(false);
        itemNameLabel.setContentAreaFilled(false);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.gridwidth = 6;
        add(itemNameLabel, gbc);

        priceLabel = new JButton("  Php"+order.price);
        priceLabel.setHorizontalAlignment(SwingConstants.LEFT);
        priceLabel.setBackground(Color.cyan);
        priceLabel.setPreferredSize(new Dimension(250, 25));
        priceLabel.setBorder(null);
        priceLabel.setOpaque(false);
        priceLabel.setContentAreaFilled(false);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(priceLabel, gbc);

        quantityLabel = new JButton("Quantity: "+order.quantity);
        quantityLabel.setHorizontalAlignment(SwingConstants.CENTER);
        quantityLabel.setBackground(Color.cyan);
        quantityLabel.setBorder(null);
        quantityLabel.setOpaque(false);
        quantityLabel.setContentAreaFilled(false);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 3;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(quantityLabel, gbc);

        arrvalDateLabel = new JButton("  Expected Date of Arrval: "+order.dateArrival);
        arrvalDateLabel.setHorizontalAlignment(SwingConstants.LEFT);
        arrvalDateLabel.setPreferredSize(new Dimension(300, 25));
        arrvalDateLabel.setBorder(null);
        arrvalDateLabel.setOpaque(false);
        arrvalDateLabel.setContentAreaFilled(false);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridheight = 1;
        gbc.gridwidth = 4;
        add(arrvalDateLabel, gbc);

        recieveButton = new JButton("  Recive!");
        recieveButton.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        recieveButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                historyOrder.ReciveOrder(order.UID);
            }
            
        });

        paymentMode = new JButton(order.orderType);
        paymentMode.setHorizontalAlignment(SwingConstants.RIGHT);
        paymentMode.setBorder(null);
        paymentMode.setOpaque(false);
        paymentMode.setContentAreaFilled(false);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        reciever = new JButton("  To be recieved by: " + order.reciever);
        reciever.setHorizontalAlignment(SwingConstants.LEFT);
        reciever.setBorder(null);
        reciever.setOpaque(false);
        reciever.setContentAreaFilled(false);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridheight = 1;
        gbc.gridwidth = 6;
        add(reciever, gbc);
        
        address = new JButton("  To be received at: " + order.address);
        address.setHorizontalAlignment(SwingConstants.LEFT);
        address.setBorder(null);
        address.setOpaque(false);
        address.setContentAreaFilled(false);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridheight = 1;
        gbc.gridwidth = 6;
        add(address, gbc);
    }

    public void CheckIfRecievable(){
        Date date = new Date();
        try {
            date = formatter.parse(order.dateArrival);
        } catch (ParseException e) {
        }
        Date dateToday = new Date();
        gbc.gridx = 4;
        gbc.gridy = 2;
        gbc.gridheight = 1;
        gbc.gridwidth = 2;
        if(date.before(dateToday)){
            add(recieveButton, gbc);
        }else{
            add(paymentMode, gbc);
        }
    }
}
