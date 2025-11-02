import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import java.awt.Insets;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ItemListener;

public class CustomerLogInFrameView extends JFrame{//This handles the frame in which the user logins as an customer
    
    ImageIcon logInBackgroundIcon;
    ImageIcon shopTitleLogInIcon;
    ImageIcon logInFieldIcon;
    ImageIcon logInBoxIcon;
    ImageIcon adminLogInIcon;
    ImageIcon submitButtonIconNeutral;
    ImageIcon submitButtonIconHover;
    ImageIcon returnButtonIconNeutral;
    ImageIcon returnButtonIconHover;
    ImageIcon exitButtonIcon;
    ImageIcon toggleShowButtonIcon;
    ImageIcon toggleHideButtonIcon;
    ImageIcon loginBoxIcon;
    JLabel logInBackgroundLabel;
    JLabel shopTitleLogInLabel;
    JLabel logInFieldLabel;
    JLabel logInIconLabel;
    JLabel customerLogInLabel;
    JLabel registerLabel;
    JLabel userNameLabel;
    JLabel passwordLabel;
    JLabel submitButtonLabel;
    JLabel loginBoxLabel;
    JButton signUpButton;
    JButton submitButton;
    JButton exitButton;
    JButton returnButton;
    JToggleButton toggleButton;
    JTextField userNameTextField;
    JPasswordField passwordField;
    JCheckBox staySignedinbox;
    JPanel logInBoxPanel;
    JPanel suggestionPanel;

    //boolean to check if password should be visible
    boolean passwordVisible;

    Color orangeCol = new Color(236, 143, 60);

    public CustomerLogInFrameView(){//Default Constructor to set the display of the Frame

        //background image
        logInBackgroundIcon= new ImageIcon("res/logInbackground.png");
        logInBackgroundLabel = new JLabel(logInBackgroundIcon);
        logInBackgroundLabel.setSize(100, 800);

        //frame customization
        setTitle("Online Shopping");
        setSize(1050, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setResizable(false);

        //shop title
        shopTitleLogInIcon = new ImageIcon("res/ShopTitleLogInPage-removebg-preview.png");
        shopTitleLogInLabel = new JLabel();
        shopTitleLogInLabel.setIcon(shopTitleLogInIcon);
        shopTitleLogInLabel.setBounds(1, 10, 550, 70);
        add(shopTitleLogInLabel);

        //logInBoxPanel
        logInBoxPanel = new JPanel();
        logInBoxPanel.setOpaque(false);
        logInBoxPanel.setBounds(120, 250, 400, 350);

        //Layout
        GridBagLayout g = new GridBagLayout();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,0,5,0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        logInBoxPanel.setLayout(g);
        
        //customer Log in label
        customerLogInLabel = new JLabel("CUSTOMER LOG IN", SwingConstants.CENTER);
        customerLogInLabel.setFont(new Font("Arial", Font.BOLD, 30));
        customerLogInLabel.setForeground(Color.BLACK);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.gridwidth = 5;
        logInBoxPanel.add(customerLogInLabel, gbc);

        //Suggestion Panel
        suggestionPanel = new JPanel(new FlowLayout());
        suggestionPanel.setOpaque(false);
        //customer register label
        registerLabel = new JLabel("No account yet?");
        registerLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        registerLabel.setForeground(Color.BLACK);
        suggestionPanel.add(registerLabel);
        //Sign Up button
        signUpButton = new JButton("Sign Up!");
        signUpButton.setFont(new Font("Arial", Font.PLAIN, 15));
        signUpButton.setForeground(new Color(150, 75, 0));
        signUpButton.setBorder(null);
        signUpButton.setOpaque(false);
        signUpButton.setContentAreaFilled(false);
        suggestionPanel.add(signUpButton);

        //logInBoxPanel
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        gbc.gridwidth = 5;
        logInBoxPanel.add(suggestionPanel, gbc);

        //UserName label
        userNameLabel = new JLabel("Username/Email:");
        userNameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        userNameLabel.setForeground(Color.BLACK);
        userNameLabel.setOpaque(true);
        userNameLabel.setBackground(orangeCol);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.05;
        gbc.fill = GridBagConstraints.BOTH;
        logInBoxPanel.add(userNameLabel, gbc);
        
        //username text field
        userNameTextField = new JTextField();
        userNameTextField.setFont(new Font("Arial", Font.BOLD, 30));
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridheight = 1;
        gbc.gridwidth = 4;
        gbc.weightx = 1.0;
        logInBoxPanel.add(userNameTextField, gbc);
        
        //password label
        passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 15));
        passwordLabel.setForeground(Color.BLACK);
        passwordLabel.setOpaque(true);
        passwordLabel.setBackground(orangeCol);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.05;
        gbc.fill = GridBagConstraints.BOTH;
        logInBoxPanel.add(passwordLabel, gbc);

        //password field
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.BOLD, 30));
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridheight = 1;
        gbc.gridwidth = 4;
        gbc.weightx = 1.0;
        logInBoxPanel.add(passwordField, gbc);
        
        //toggle button
        toggleShowButtonIcon = LoadIcon(new ImageIcon("res/show-password1.png"), 35, 35);
        toggleHideButtonIcon = LoadIcon(new ImageIcon("res/hide-password1.png"), 35, 35);
        toggleButton = new JToggleButton(toggleShowButtonIcon);
        toggleButton.setBorder(null);
        toggleButton.setOpaque(false);
        toggleButton.setContentAreaFilled(false);
        gbc.gridx = 4;
        gbc.gridy = 4;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        logInBoxPanel.add(toggleButton, gbc); 
        
        //stay signed in
        staySignedinbox = new JCheckBox("Stay Signed in");
        staySignedinbox.setFont(new Font("Arial", Font.PLAIN, 15));
        staySignedinbox.setForeground(Color.BLACK);
        staySignedinbox.setOpaque(false);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridheight = 1;
        gbc.gridwidth = 5;
        logInBoxPanel.add(staySignedinbox, gbc);

        //Submit Button
        submitButtonIconNeutral = new ImageIcon("res/SubmitButtonNeutral.png");
        submitButtonIconNeutral = LoadIcon(submitButtonIconNeutral, 40, 225);
        submitButtonIconHover = new ImageIcon("res/SubmitButtonHover.png");
        submitButtonIconHover = LoadIcon(submitButtonIconHover, 40, 225);
        submitButton = new JButton(submitButtonIconNeutral);
        submitButton.setBorder(null);
        submitButton.setContentAreaFilled(false);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridheight = 1;
        gbc.gridwidth = 5;
        gbc.fill = GridBagConstraints.NONE;
        logInBoxPanel.add(submitButton, gbc);

        //return Button
        returnButtonIconNeutral = new ImageIcon("res/returnButtonNeutral.png");
        returnButtonIconNeutral = LoadIcon(returnButtonIconNeutral, 40, 225);
        returnButtonIconHover = new ImageIcon("res/returnButtonHover.png");
        returnButtonIconHover = LoadIcon(returnButtonIconHover, 40, 225);
        returnButton = new JButton(returnButtonIconNeutral);
        returnButton.setBorder(null);
        returnButton.setContentAreaFilled(false);
        
        //logInBoxPanel
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridheight = 1;
        gbc.gridwidth = 5;
        gbc.fill = GridBagConstraints.NONE;
        logInBoxPanel.add(returnButton, gbc);
        
        add(logInBoxPanel);


        loginBoxIcon = new ImageIcon("res/logInbox-removebg-preview.png");
        loginBoxIcon = LoadIcon(loginBoxIcon, 400, 500);
        loginBoxLabel = new JLabel(loginBoxIcon);
        loginBoxLabel.setBounds(70, 225, 500, 400);
        add(loginBoxLabel);

        //exit Button
        exitButtonIcon = new ImageIcon("res/exitButton-removebg-preview.png");
        exitButton = new JButton(exitButtonIcon );
        exitButton.setBounds(1000, 6, 23, 20);
        exitButton.setBorder(null);
        exitButton.setOpaque(false);
        exitButton.setContentAreaFilled(false);
        add(exitButton );


        //customer Log In icon
        adminLogInIcon = new ImageIcon("res/LogInIcon-removebg-preview.png");
        logInIconLabel = new JLabel();
        logInIconLabel.setIcon(adminLogInIcon);
        logInIconLabel.setBounds(590, 200, 600, 400);
        add(logInIconLabel);


        //add background image to the frame
        add(logInBackgroundLabel);
    }

    public void setButtonListener(ActionListener listener) {//Sets all button listener and mouser hover methods
        submitButton.addActionListener(listener);
        returnButton.addActionListener(listener);
        exitButton.addActionListener(listener);
        signUpButton.addActionListener(listener);
        toggleButton.addActionListener(listener);

        submitButton.addMouseListener(new java.awt.event.MouseAdapter() {//Sets the effect when button is hovered by cursor
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                submitButton.setIcon(submitButtonIconHover);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                submitButton.setIcon(submitButtonIconNeutral);
            }
        });
        returnButton.addMouseListener(new java.awt.event.MouseAdapter() {//Sets the effect when button is hovered by cursor
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                returnButton.setIcon(returnButtonIconHover);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                returnButton.setIcon(returnButtonIconNeutral);
            }
        });
        
        signUpButton.addMouseListener(new java.awt.event.MouseAdapter() {//Sets the effect when button is hovered by cursor
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                signUpButton.setForeground(orangeCol);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                signUpButton.setForeground(new Color(150, 75, 0));
            }
        });
    }

    public void setItemListener(ItemListener listener) {//------------------------------TODO
        staySignedinbox.addItemListener(listener);
    }

    public void showHidePassword(){//This switched between the password visibility in the textbox

        if (passwordVisible) {
            passwordField.setEchoChar('•');
            toggleButton.setIcon(toggleHideButtonIcon);
            passwordVisible = false;
           } else {
            passwordField.setEchoChar((char) 0);
            toggleButton.setIcon(toggleShowButtonIcon);
            passwordVisible = true;
           }
    }

    public void clearTextFields(){//Resets the texts of all the textboxes
                     
            userNameTextField.setText("");
            passwordField.setText("");
    }

    public ImageIcon LoadIcon(ImageIcon imageIcon, int NEW_HEIGHT, int NEW_WIDTH){//Loads the image and resizes with with the given height and width
        Image image = imageIcon.getImage();
        Image newimg = image.getScaledInstance(NEW_WIDTH, NEW_HEIGHT,  java.awt.Image.SCALE_SMOOTH);
        return new ImageIcon(newimg); 
    }

    public void ResetBtnIcons(){//Resets all the buttons to avoid hovering bugs
        returnButton.setIcon(returnButtonIconNeutral);
        signUpButton.setForeground(new Color(150, 75, 0));
        submitButton.setIcon(submitButtonIconNeutral);
    }
  
}
