import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import java.awt.Insets;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CheckOutPanelView extends JPanel {

    RecieptPanelView recieptPanelView;
    int totalPrice;
    int totalItems;

    String defaultTxt = "";

    JLabel nameLabel;
    JLabel addressLabel;
    JLabel mobNumberLabel;
    JLabel modePaymentLabel;
    JLabel itemNumberLabel;
    JLabel priceTotalLabel;
    JLabel paymentAmountLabel;
    JLabel accNumberLabel;

    JTextField addressTxtbox;
    JTextField mobNumberTxtbox;
    JTextField nameTxtbox;
    JTextField paymentAmountTxtbox;
    JTextField accNumberTxtbox;

    JComboBox<String> modePaymentComboBox;

    Color orangeCol = new Color(236, 143, 60);
    GridBagLayout g;
    GridBagConstraints gbc;

    int textFieldWith = 300;
    int textFieldHeight = 30;

    public CheckOutPanelView(RecieptPanelView recieptPanelView) {
        this.recieptPanelView = recieptPanelView;
        setUpView();
        updateChangeVisibility(false); 
    }

    public void setUpView() {
        g = new GridBagLayout();
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        setLayout(g);

        itemNumberLabel = new JLabel("Total Items: ");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(itemNumberLabel, gbc);

        priceTotalLabel = new JLabel("Total Price: ");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(priceTotalLabel, gbc);   
        
        nameLabel = new JLabel("Receiver: ");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(nameLabel, gbc);

        nameTxtbox = new JTextField();
        nameTxtbox.setFont(new Font(defaultTxt, ABORT, 15));
        nameTxtbox.setPreferredSize(new Dimension(textFieldWith, textFieldHeight));
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(nameTxtbox, gbc);

        addressLabel = new JLabel("Address: ");
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(addressLabel, gbc);

        addressTxtbox = new JTextField();
        addressTxtbox.setFont(new Font(defaultTxt, ABORT, 15));
        addressTxtbox.setPreferredSize(new Dimension(textFieldWith, textFieldHeight));
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(addressTxtbox, gbc);

        mobNumberLabel = new JLabel("Mobile number:");
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(mobNumberLabel, gbc);

        mobNumberTxtbox = new JTextField();
        mobNumberTxtbox.setFont(new Font(defaultTxt, ABORT, 15));
        mobNumberTxtbox.setPreferredSize(new Dimension(textFieldWith, textFieldHeight));
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(mobNumberTxtbox, gbc);

        modePaymentLabel = new JLabel("Mode of Payment: ");
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(modePaymentLabel, gbc);

        String categoriesString[] = {"Mode of Payment", "COD", "Credit/Debit Card", "Mobile Wallet"};
        modePaymentComboBox = new JComboBox<>(categoriesString);
        modePaymentComboBox.setPreferredSize(new Dimension(textFieldWith, textFieldHeight));
        modePaymentComboBox.setBackground(orangeCol);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(modePaymentComboBox, gbc);
        modePaymentComboBox.addItemListener(new ItemListener() {

            @Override
            public void itemStateChanged(ItemEvent e) {
                if(modePaymentComboBox.getSelectedItem().toString().equals("COD") || modePaymentComboBox.getSelectedItem().toString().equals("Mode of Payment")){
                    ToggleAccountNumber(false);
                }
                else{
                    ToggleAccountNumber(true);
                }
            }
            
        });

        paymentAmountLabel = new JLabel("Payment Amount: ");
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(paymentAmountLabel, gbc);

        paymentAmountTxtbox = new JTextField();
        paymentAmountTxtbox.setFont(new Font(defaultTxt, ABORT, 15));
        paymentAmountTxtbox.setPreferredSize(new Dimension(textFieldWith, textFieldHeight));
        paymentAmountTxtbox.setEditable(false);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = 7;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(paymentAmountTxtbox, gbc);

        accNumberLabel = new JLabel("ACCOUNT NUMBER");
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        accNumberLabel.setEnabled(false);
        add(accNumberLabel, gbc);

        accNumberTxtbox = new JTextField();
        accNumberTxtbox.setFont(new Font(defaultTxt, ABORT, 15));
        accNumberTxtbox.setPreferredSize(new Dimension(textFieldWith, textFieldHeight));
        accNumberTxtbox.setEditable(false);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = 8;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(accNumberTxtbox, gbc);

    }

        public void updateLabels(int totalPrice, int totalItems) {
        priceTotalLabel.setText("Total Price: " + totalPrice);
        itemNumberLabel.setText("Total Items: " + totalItems);
        }

        public void updateCheckoutView() {
            totalPrice = recieptPanelView.TotalPrice();
            totalItems = recieptPanelView.TotalQuantity();
            updateLabels(totalPrice, totalItems);
        }

        public String getAddress() {
            return addressTxtbox.getText();
        }
    
        public String getMobile() {
            return mobNumberTxtbox.getText();
        }

        public String getName(){
            return nameTxtbox.getText();
        }

        public void updateChangeVisibility(boolean isVisible) {
            paymentAmountLabel.setVisible(isVisible);
            paymentAmountTxtbox.setVisible(isVisible);
        }

        public String getPayment() {
            return paymentAmountTxtbox.getText();
        }
        public void ToggleAccountNumber(boolean condition){
            accNumberLabel.setEnabled(condition);
            accNumberTxtbox.setEditable(condition);
        }
        public boolean checkformValidity(){
            if(addressTxtbox.getText().equals("") || 
            mobNumberTxtbox.getText().equals("") ||
            modePaymentComboBox.getSelectedItem().toString().equals("Mode of Payment")){
                JOptionPane.showMessageDialog(this, "Please fill out form correctly", "Form Validity", JOptionPane.OK_OPTION);
                return false;
            }
            return true;
        }

}

