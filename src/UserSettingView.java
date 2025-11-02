import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class UserSettingView extends JFrame{

    ImageIcon backgroundIcon;
    ImageIcon shopTitleIcon;
    ImageIcon exitButtonIcon;
    
    JLabel backgroundLabel;
    JLabel shopTitleLabel;
    
    JButton exitButton;
    JButton homeButton;
    public UserSettingView(){
        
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

    }

    
    public ImageIcon LoadIcon(ImageIcon imageIcon, int NEW_HEIGHT, int NEW_WIDTH){
        Image image = imageIcon.getImage();
        Image newimg = image.getScaledInstance(NEW_WIDTH, NEW_HEIGHT,  java.awt.Image.SCALE_SMOOTH);
        return new ImageIcon(newimg); 
    }
}
