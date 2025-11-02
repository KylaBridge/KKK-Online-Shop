import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.NumberFormat;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.NumberFormatter;

public class AddItemView extends JPanel {// This panel class handles whenever an item need to be: added, modified,
                                         // deleted
    ImageIcon itemIMG;

    // Default Item Settings to avoid null values
    String itemName = "Item Name";
    String price = "0.00";
    String category = "";
    String stock = "0";

    int imgHeight = 200;
    int imgWidth = 200;

    JFormattedTextField itemNameTxtbox;
    JFormattedTextField itemPriceTxtbox;
    JFormattedTextField itemStockTxtbox;
    JComboBox catergoryCombobox;

    JLabel imgJLabel;
    JLabel itemNameLabel;
    JLabel itemPriceLabel;
    JLabel itemCategoryLabel;
    JLabel itemStockLabel;

    JButton browseBtn;
    Color orangeCol = new Color(236, 143, 60);
    GridBagLayout g;
    GridBagConstraints gbc;
    BufferedImage buffered = null;

    public AddItemView() {// Default Constructor which sets the image of an item to default and set up the
                          // view to default
        itemIMG = LoadIcon(new ImageIcon("res/itemIMG/item.png"), imgHeight, imgWidth);
        SetupView();
    }

    public ImageIcon LoadIcon(ImageIcon imageIcon, int NEW_HEIGHT, int NEW_WIDTH) {// Loads the image and resizes with
                                                                                   // with the given height and width
        Image image = imageIcon.getImage();
        Image newimg = image.getScaledInstance(NEW_WIDTH, NEW_HEIGHT, java.awt.Image.SCALE_SMOOTH);
        return new ImageIcon(newimg);
    }

    public void SetupView() {// Sets up the view of the panel

        g = new GridBagLayout();
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        setLayout(g);

        imgJLabel = new JLabel();
        imgJLabel.setIcon(LoadIcon(itemIMG, imgHeight, imgWidth));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.gridwidth = 2;
        add(imgJLabel, gbc);

        browseBtn = new JButton("Browse");
        browseBtn.setPreferredSize(new Dimension(125, 75));
        gbc.gridx = 2;
        gbc.gridy = 0;
        add(browseBtn, gbc);

        itemNameLabel = new JLabel("Item Name");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(itemNameLabel, gbc);

        itemNameTxtbox = new JFormattedTextField();
        itemNameTxtbox.setFont(new Font(itemName, ABORT, 15));
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(itemNameTxtbox, gbc);

        itemPriceLabel = new JLabel("Item Price");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(itemPriceLabel, gbc);

        NumberFormat format = NumberFormat.getInstance();
        NumberFormatter formatter = new NumberFormatter(format);
        formatter.setValueClass(Integer.class);
        formatter.setMinimum(0);
        formatter.setMaximum(Integer.MAX_VALUE);
        formatter.setAllowsInvalid(false);
        formatter.setCommitsOnValidEdit(true);

        itemPriceTxtbox = new JFormattedTextField(formatter);
        itemPriceTxtbox.setFont(new Font(itemName, ABORT, 15));
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(itemPriceTxtbox, gbc);

        itemCategoryLabel = new JLabel("Category");
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(itemCategoryLabel, gbc);

        String categoriesString[] = { "Categories", "Home", "Electronics", "Fashion", "Health & Beauty", "Groceries" };
        catergoryCombobox = new JComboBox<>(categoriesString);
        catergoryCombobox.setBounds(840, 110, 100, 40);
        catergoryCombobox.setBackground(orangeCol);
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(catergoryCombobox, gbc);

        itemStockLabel = new JLabel("Initial Stocks:");
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        add(itemStockLabel, gbc);

        itemStockTxtbox = new JFormattedTextField(formatter);
        itemStockTxtbox.setFont(new Font(itemName, ABORT, 15));
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridheight = 1;
        gbc.gridwidth = 3;
        add(itemStockTxtbox, gbc);
    }

    public void clearLabels() {// Removes previous inputs from the user and resets the Add Item Panel
        resetIMG();
        itemNameTxtbox.setText("");
        itemPriceTxtbox.setText("");
        itemStockTxtbox.setText("");
        catergoryCombobox.setSelectedIndex(0);
    }

    public void setButtonListener(ActionListener listener) {// Sets all button to it's listener
        browseBtn.addActionListener(listener);
    }

    public void resetIMG() {// Resets item image of the panel to default image
        buffered = null;
        imgJLabel.setIcon(LoadIcon(new ImageIcon("res/itemIMG/item.png"), imgHeight, imgWidth));
    }

    public void ChooseImage() {// Gives the user a file chooser to be able to choose an image from their
                               // directory and saves it only on a buffer
        resetIMG();
        // set up for file chooser
        JFileChooser chooserNgBuhayMo = new JFileChooser();

        // filter for the file chooser to only choose image formats
        FileNameExtensionFilter fnwf = new FileNameExtensionFilter("PNG JPG and JPEG", "png", "jpg", "jpeg");
        chooserNgBuhayMo.addChoosableFileFilter(fnwf);

        // Opens the file chooser and checks the chosen file
        int choosen = chooserNgBuhayMo.showOpenDialog(this);

        if (choosen == chooserNgBuhayMo.APPROVE_OPTION) {// If user chose OK button
            // gets the selected file
            File f = chooserNgBuhayMo.getSelectedFile();
            try {
                // Stores the chosen image to a buffered image
                // (The user has not yet confirmed to SET/APPLY the image
                // for the item insted only CHOSEN the image for the item
                // thus only saving it on a buffer)
                buffered = cropImageToCenter(ImageIO.read(f));

                imgJLabel.setIcon(LoadIcon(new ImageIcon(buffered), imgHeight, imgWidth)); // -------------------
                                                                                           // Cropped Image
                // imgJLabel.setIcon(LoadIcon(ico, imgHeight, imgWidth)); //-------------------
                // Stretched Image
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public String SaveImg(String path) {// Saves the image for the Item to the directory of the program

        try {
            // Creates a file to store the image
            File f = new File(path);

            // Gets the buffered Image which was saved from ChooseImage() function
            buffered = cropImageToCenter(ImageIO.read(f));

            // returns the path of where the image was saved
            return SaveImg();

        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    public String SaveImg() {// A save image instance in which the user did not provide an image thus setting
                             // a default image

        // Creates a file for the image
        File img = new File("res/itemIMG/" + itemNameTxtbox.getText() + ".png");

        if (buffered != null) {// check if there was no buffered image that was saved by the user
            try {
                // Saves the buffered image as a png
                ImageIO.write(buffered, "png", img);
            } catch (IOException e) {
                e.printStackTrace();
            }
            // this returns the path in which the image was saved
            return "res/itemIMG/" + itemNameTxtbox.getText() + ".png";
        } else {// if there was no buffered image this returns the path of the default image of
                // an item
            return "res/itemIMG/item.png";
        }
    }

    // this removes an image from the directory of this program
    // (avoid image duplication/leaks when items are modified/deleted)
    public boolean RemoveImg(String path) {

        // Creates a file to store the image;
        File myObj = new File("res/itemIMG/" + path);

        // deletes the file and returns false if no file was deleted else returns true
        return myObj.delete();
    }

    // Crops the image to a 1:1 ratio from its center
    // (this avoids stretching an image)
    public BufferedImage cropImageToCenter(BufferedImage buffed) {

        // Creates variables to handle the crop
        // x = where in the horizontal axis to crop
        // y = where in the vertical axis to crop
        // width = the width of the croped image
        // height = the height of the croped image
        int x, y, width, height;

        // checks which part of the image is longer (height or width)
        // then sets the variables on where/how to crop the image
        if (buffed.getHeight() > buffed.getWidth()) {
            // Fromula for cropping (self-made)
            height = buffed.getWidth();
            width = height;
            x = 0;
            y = (buffed.getHeight() - width) / 2;
        } else {
            // Fromula for cropping (self-made)
            height = buffed.getHeight();
            width = height;
            y = 0;
            x = (buffed.getWidth() - height) / 2;
        }
        return buffed.getSubimage(x, y, width, height);// returns a subimage that is croped
    }

    // Handles the display of the item that is being modified to the panel
    public void SetAddItem(String imgPath, String itemName, String ItemPrice, String caterogry, String stock) {
        imgJLabel.setIcon(LoadIcon(new ImageIcon(imgPath), imgHeight, imgWidth));
        itemNameTxtbox.setText(itemName);
        itemPriceTxtbox.setText("");
        itemStockTxtbox.setText(stock);
        catergoryCombobox.setSelectedItem(caterogry);
    }

    // An instance of the SetAddItem() in which an item object is passed as a
    // parameter
    public void SetAddItem(Item item) {
        SetAddItem(item.imgPath, item.name, item.price, item.category, item.stock);
    }
}
