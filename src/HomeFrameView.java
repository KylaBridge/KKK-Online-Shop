import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;

public class HomeFrameView extends JFrame {

    JFrame homeWindow;
    JLabel backgroundLabel;
    JLabel welcomeLabel;
    JLabel cartLabel;
    JLabel shopTitleLabel;
    JLabel tagLineLabel;
    JLabel exitButtonLabel;
    ImageIcon backgroundIcon;

    ImageIcon adminButtonIcon;
    ImageIcon adminButtonIconHover;
    ImageIcon customerButtonIcon;
    ImageIcon customerButtonIconHover;
    
    ImageIcon exitButtonIcon;
    ImageIcon cartIcon;
    ImageIcon shopTitleIcon;
    JButton adminButton;
    JButton customerButton;
    JButton exitButton;


    public HomeFrameView(){

        //background image
        backgroundIcon = new ImageIcon("ONLINESHOPPINGFINAL\\res\\background.PNG");
        backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setSize(1050, 800);
   
        //home frame
        homeWindow = new JFrame("Online Shopping"); 
        homeWindow.setSize(1050, 800);
        homeWindow.setLayout(null);
        homeWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        homeWindow.setLocationRelativeTo(null);
        homeWindow.setUndecorated(true);
        homeWindow.setResizable(false);

        //cartIcon
        cartIcon = new ImageIcon("ONLINESHOPPINGFINAL\\res\\cartIcon-removebg-preview.png");
        cartLabel = new JLabel();
        cartLabel.setIcon(cartIcon);
        cartLabel.setBounds(500, 280, 500, 300);
        homeWindow.add(cartLabel);

        //shopTitleIcon
        shopTitleIcon = new ImageIcon("ONLINESHOPPINGFINAL\\res\\shopTitleIcon-removebg-preview.png");
        shopTitleLabel = new JLabel();
        shopTitleLabel.setIcon(shopTitleIcon);
        shopTitleLabel.setBounds(460, 75, 400, 200);
        homeWindow.add(shopTitleLabel);

        //adminButtonIcons
        Dimension ButtonSize = SimplifyDim(581, 477, 0.4);
        adminButtonIcon = new ImageIcon("ONLINESHOPPINGFINAL\\res\\homeframe\\AdminButtonNeutral.png");
        adminButtonIconHover = new ImageIcon("ONLINESHOPPINGFINAL\\res\\homeframe\\AdminButtonHover.png");
        adminButtonIcon = LoadIcon(adminButtonIcon, (int)ButtonSize.getHeight(), (int)ButtonSize.getWidth());
        adminButtonIconHover = LoadIcon(adminButtonIconHover, (int)ButtonSize.getHeight(), (int)ButtonSize.getWidth());
        //adminButton
        adminButton = new JButton(adminButtonIcon);
        adminButton.setBorder(null);
        adminButton.setBounds(55, 120, 200, 300);
        adminButton.setOpaque(false);
        adminButton.setContentAreaFilled(false);
        homeWindow.add(adminButton);

        
        //adminButtonIcons
        customerButtonIcon = new ImageIcon("ONLINESHOPPINGFINAL\\res\\homeframe\\CustomerButtonNeutral.png");
        customerButtonIconHover = new ImageIcon("ONLINESHOPPINGFINAL\\res\\homeframe\\CustomerButtonHover.png");
        customerButtonIcon = LoadIcon(customerButtonIcon, (int)ButtonSize.getHeight(), (int)ButtonSize.getWidth());
        customerButtonIconHover = LoadIcon(customerButtonIconHover, (int)ButtonSize.getHeight(), (int)ButtonSize.getWidth());
        //customerButton
        customerButton = new JButton(customerButtonIcon);
        customerButton.setBorder(null);
        customerButton.setBounds(55, 420, 200, 300);
        customerButton.setOpaque(false);
        customerButton.setContentAreaFilled(false);
        homeWindow.add(customerButton);

        //exit Button
        exitButtonIcon = new ImageIcon("ONLINESHOPPINGFINAL\\res\\exitButton-removebg-preview.png");
        exitButton = new JButton(exitButtonIcon );
        exitButton.setBounds(1000, 6, 23, 20);
        exitButton.setBorder(null);
        exitButton.setOpaque(false);
        exitButton.setContentAreaFilled(false);
        homeWindow.add(exitButton );

        //Welcome Label
        welcomeLabel = new JLabel("WELCOME!");
        welcomeLabel.setFont(new Font("Bank Gothic", Font.BOLD, 40));
        welcomeLabel.setForeground(new Color(242, 198, 73));
        welcomeLabel.setBounds(50, 40, 230, 90);
        homeWindow.add(welcomeLabel);

        //tagLine Label
        tagLineLabel = new JLabel("A PLACE WHERE YOU CAN GET IT ALL.");
        tagLineLabel.setFont(new Font("Algerian", Font.BOLD, 18));
        tagLineLabel.setForeground(Color.BLACK);
        tagLineLabel.setBounds(500, 550, 400, 90);
        homeWindow.add(tagLineLabel);

        ImageIcon imageIcon = new ImageIcon("ONLINESHOPPINGFINAL\\res\\FinalFinalFinalProduct_lowres.gif");
        JLabel label = new JLabel(imageIcon);
        label.setBounds(305, 0, 745, 800);
        homeWindow.add(label);
        
        //add backgroundImg to the frame
        homeWindow.add(backgroundLabel);
    }

    public void setButtonListener(ActionListener listener) {

        adminButton.addActionListener(listener);
        customerButton.addActionListener(listener);
        exitButton.addActionListener(listener);

        adminButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                adminButton.setIcon(adminButtonIconHover);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                adminButton.setIcon(adminButtonIcon);
            }
        });

        customerButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                customerButton.setIcon(customerButtonIconHover);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                customerButton.setIcon(customerButtonIcon);
            }
        });
        
    }
    
    public ImageIcon LoadIcon(ImageIcon imageIcon, int NEW_HEIGHT, int NEW_WIDTH){
        Image image = imageIcon.getImage();
        Image newimg = image.getScaledInstance(NEW_WIDTH, NEW_HEIGHT,  java.awt.Image.SCALE_SMOOTH);
        return  new ImageIcon(newimg);
    }

    Dimension SimplifyDim(int height, int width, Double multiplier){
        double temp = (height/width)*multiplier;
        height *= temp;
        width *= temp;
        return new Dimension(width, height);
    }

    public void ResetBtnIcons(){
        customerButton.setIcon(customerButtonIcon);
        adminButton.setIcon(adminButtonIcon);
    }
}

