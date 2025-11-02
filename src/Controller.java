import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.JOptionPane;

public class Controller {
    
    private HomeFrameView homeView;
    private CustomerLogInFrameView customerLogInFrameView;
    private CustomerSignUpFrameView customerSignUpFrameView;
    private AdminLogInFrameView adminLogInFrameView;
    private AdminSignUpFrameView adminSignUpFrameView;
    CatalogFrameView catalogFrameView;
    private ButtonListener btnListener;
    LogInModel loginModel;
    private CuzItemListener cuzItemListener;
    private CartFrameView cartFrameView;
    CartModel cartModel;
    private HistoryOrder historyOrder;
    UserSettingView userSettingView;

    boolean adminStayin = false;
    boolean customerStayin = false;

    public Controller(HomeFrameView homeView, CustomerLogInFrameView customerLogInFrameView,CustomerSignUpFrameView customerSignUpFrameView, AdminLogInFrameView adminLogInFrameView, AdminSignUpFrameView adminSignUpFrameView, CatalogFrameView catalogFrameView, LogInModel loginModel, CartFrameView cartFrameView, CartModel cartModel, HistoryOrder historyOrder, UserSettingView userSettingView) {
        this.homeView = homeView;
        this.customerLogInFrameView = customerLogInFrameView;
        this.customerSignUpFrameView = customerSignUpFrameView;
        this.adminLogInFrameView = adminLogInFrameView;
        this.adminSignUpFrameView = adminSignUpFrameView;
        this.catalogFrameView = catalogFrameView;
        this.loginModel = loginModel;
        this.cartModel = cartModel;
        this.cartFrameView = cartFrameView;
        this.historyOrder = historyOrder;
        this.userSettingView = userSettingView;

        btnListener = new ButtonListener();   

        this.homeView.setButtonListener(btnListener);
        this.customerLogInFrameView.setButtonListener(btnListener);
        this.customerSignUpFrameView.setButtonListener(btnListener);
        this.adminLogInFrameView.setButtonListener(btnListener);
        this.adminSignUpFrameView.setButtonListener(btnListener);
        this.catalogFrameView.setButtonListener(btnListener);
        this.cartFrameView.setButtonListener(btnListener, this);
        this.historyOrder.setButtonListener(btnListener, this);

        cuzItemListener = new CuzItemListener();

        this.catalogFrameView.setItemListener(cuzItemListener, this);
        this.adminLogInFrameView.setItemListener(cuzItemListener);
        this.customerLogInFrameView.setItemListener(cuzItemListener);

        //----------------------------------------------------------TEST----------------------------------------------------------//
        if(loginModel.checkCurrentUser()){
                homeView.homeWindow.dispose();
                loginModel.getCurrentUser();
                catalogFrameView.ReloadItems();
                if(loginModel.isUserAdmin(loginModel.uid)){
                        catalogFrameView.AdminView();
                }
                else{
                        catalogFrameView.CustomerView();
                }
                catalogFrameView.setVisible(true);
        }
        else{
                homeView.homeWindow.setVisible(true);
        }
        // homeView.homeWindow.dispose();
        // historyOrder.ReloadItems();
        // historyOrder.setVisible(true);
    }

    // ActionListener implementation

    private class CuzItemListener implements ItemListener {

        @Override
        public void itemStateChanged(ItemEvent e) {
                if (e.getSource() == catalogFrameView.categoriesComboBox) {
                        if(e.getItem().equals(catalogFrameView.categoriesComboBox.getSelectedItem())){
                                catalogFrameView.setCategory(e.getItem().toString());
                        }
                }
                else if (e.getSource() == adminLogInFrameView.staySignedinbox){
                        if(e.getStateChange() == 1){
                                adminStayin = true;
                        }else{
                                adminStayin = false;
                        }
                }else if (e.getSource() == customerLogInFrameView.staySignedinbox){
                        if(e.getStateChange() == 1){
                                customerStayin = true;
                        }else{
                                customerStayin = false;
                        }
                }
        }
        
    }
    private class ButtonListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent clickEvent) {
                //--------------------------------------HOME VIEW BUTTONS--------------------------------------//
                if (clickEvent.getSource() == homeView.adminButton) {
                        homeView.ResetBtnIcons();
                        adminLogInFrameView.setVisible(true);
                        homeView.homeWindow.dispose(); 
                
                }else if(clickEvent.getSource() == homeView.customerButton) {
                        homeView.ResetBtnIcons();
                        customerLogInFrameView.setVisible(true);
                        homeView.homeWindow.dispose(); 
                        
                }
                
                
                
                //--------------------------------------CUSTOMER LOGIN VIEW BUTTONS--------------------------------------//
                else if(clickEvent.getSource() == customerLogInFrameView.submitButton){
                        customerLogInFrameView.ResetBtnIcons();
                        String username = customerLogInFrameView.userNameTextField.getText();
                        String password = new String(customerLogInFrameView.passwordField.getPassword());
                        loginModel.readFile("customer");
                        loginModel.fileCountLine();
                        customerLogInFrameView.clearTextFields();
                        if(loginModel.dataChecker(username, password, false, customerStayin)){
                                customerLogInFrameView.clearTextFields();
                                catalogFrameView.CustomerView();
                                catalogFrameView.setVisible(true);
                                customerLogInFrameView.dispose();
                        }
                        
                }else if(clickEvent.getSource() == customerLogInFrameView.returnButton){
                        customerLogInFrameView.ResetBtnIcons();
                        homeView.homeWindow.setVisible(true);
                        customerLogInFrameView.dispose();
                        customerLogInFrameView.clearTextFields();
                
                }else if(clickEvent.getSource() == customerLogInFrameView.signUpButton){
                        customerLogInFrameView.ResetBtnIcons();
                        customerSignUpFrameView.setVisible(true);
                        customerLogInFrameView.dispose();
                        customerLogInFrameView.clearTextFields();

                }else if(clickEvent.getSource() == customerLogInFrameView.toggleButton){
                        customerLogInFrameView.showHidePassword();
                }
                
                
                
                //--------------------------------------CUSTOMER SIGNUP VIEW BUTTONS--------------------------------------//
                else if(clickEvent.getSource() == customerSignUpFrameView.submitButton){
                        customerSignUpFrameView.ResetBtnIcons();
                        String email = customerSignUpFrameView.emailTextField.getText();
                        String username = customerSignUpFrameView.userNameTextField.getText();
                        String password = new String(customerSignUpFrameView.passwordField.getPassword());
                        loginModel.fileCountLine();
                        if(loginModel.addData(username, password, email, false)){
                                JOptionPane.showMessageDialog(null, "Account created successfully! You can log in now.");
                        }
                        customerSignUpFrameView.clearTextFields();
                        
                }else if(clickEvent.getSource() == customerSignUpFrameView.returnButton){
                        customerSignUpFrameView.ResetBtnIcons();
                        homeView.homeWindow.setVisible(true);
                        customerSignUpFrameView.dispose();
                        customerSignUpFrameView.clearTextFields();

                }else if(clickEvent.getSource() == customerSignUpFrameView.toggleButton){
                        customerSignUpFrameView.showHidePassword();
                
                }else if(clickEvent.getSource() == customerSignUpFrameView.logInButton){
                        customerSignUpFrameView.ResetBtnIcons();
                        customerLogInFrameView.setVisible(true);
                        customerSignUpFrameView.dispose();

                }
                
                
                
                //--------------------------------------ADMIN LOGIN VIEW BUTTONS--------------------------------------//
                else if(clickEvent.getSource() == adminLogInFrameView.submitButton){
                        adminLogInFrameView.ResetBtnIcons();
                        String username = adminLogInFrameView.userNameTextField.getText();
                        String password = new String(adminLogInFrameView.passwordField.getPassword());
                        loginModel.readFile("admin");
                        loginModel.fileCountLine();
                        adminLogInFrameView.clearTextFields();
                        if(loginModel.dataChecker(username, password, true, adminStayin)){
                        catalogFrameView.AdminView();
                        catalogFrameView.setVisible(true);
                        adminLogInFrameView.dispose();
                        }

                }else if(clickEvent.getSource() == adminLogInFrameView.returnButton){
                        adminLogInFrameView.ResetBtnIcons();
                        homeView.homeWindow.setVisible(true);
                        adminLogInFrameView.dispose();
                        adminLogInFrameView.clearTextFields();

                }else if(clickEvent.getSource() == adminLogInFrameView.signUpButton){
                        adminLogInFrameView.ResetBtnIcons();
                        adminSignUpFrameView.setVisible(true);
                        adminLogInFrameView.dispose(); 
                        adminLogInFrameView.clearTextFields();

                }else if(clickEvent.getSource() == adminLogInFrameView.toggleButton){
                        adminLogInFrameView.showHidePassword();
                
                }
                
                
                
                //--------------------------------------ADMIN SIGNUP VIEW BUTTONS--------------------------------------//
                else if(clickEvent.getSource() == adminSignUpFrameView.submitButton){
                        adminSignUpFrameView.ResetBtnIcons();
                        String email = adminSignUpFrameView.emailTextField.getText();
                        String username = adminSignUpFrameView.userNameTextField.getText();
                        String password = new String(adminSignUpFrameView.passwordField.getPassword());
                        loginModel.fileCountLine();
                        if(loginModel.addData(username, password, email, true)){
                        JOptionPane.showMessageDialog(null, "Account created successfully! You can log in now.");
                        }

                        adminSignUpFrameView.clearTextFields();

                }else if(clickEvent.getSource() == adminSignUpFrameView.returnButton){
                        adminSignUpFrameView.ResetBtnIcons();
                        homeView.homeWindow.setVisible(true);
                        adminSignUpFrameView.dispose();
                        adminSignUpFrameView.clearTextFields();

                }else if(clickEvent.getSource() == adminSignUpFrameView.logInButton){
                        adminSignUpFrameView.ResetBtnIcons();
                        adminLogInFrameView.setVisible(true);
                        adminSignUpFrameView.dispose();
                }else if(clickEvent.getSource() == adminSignUpFrameView.toggleButton){
                        adminSignUpFrameView.showHidePassword();

                }
                
                
                
                //--------------------------------------CATALOG VIEW BUTTONS--------------------------------------//
                else if(clickEvent.getSource() == catalogFrameView.homeButton){
                if(loginModel.logout()){
                        catalogFrameView.dispose();
                        homeView.homeWindow.setVisible(true);
                }
                }else if(clickEvent.getSource() == catalogFrameView.addItem.browseBtn){
                        catalogFrameView.addItem.ChooseImage();
                }else if(clickEvent.getSource() == catalogFrameView.addItemButton){
                catalogFrameView.AddNewItem();
                }else if(clickEvent.getSource() == catalogFrameView.searchButton){
                        catalogFrameView.searchItem();
                }else if(clickEvent.getSource() == catalogFrameView.cartButton){
                        catalogFrameView.dispose();
                        cartFrameView.ReloadItems();
                        cartFrameView.setVisible(true);
                }else if(clickEvent.getSource() == catalogFrameView.historyOrderButton){
                        catalogFrameView.dispose();
                        historyOrder.ReloadItems();
                        historyOrder.setVisible(true);
                }else if(clickEvent.getSource() == catalogFrameView.userSettingButton){
                        catalogFrameView.dispose();
                        userSettingView.setVisible(true);
                }
                
                
        
                //--------------------------------------CART VIEW BUTTONS--------------------------------------//
                else if(clickEvent.getSource() == cartFrameView.homeButton){
                        cartFrameView.dispose();
                        cartFrameView.recieptPanelView.ClearView();
                        catalogFrameView.ReloadItems();
                        catalogFrameView.setVisible(true);
                }else if(clickEvent.getSource() == cartFrameView.checkOut){
                        cartFrameView.CheckOut();
                }else if(clickEvent.getSource() == cartFrameView.historyOrderButton){
                        cartFrameView.dispose();
                        cartFrameView.recieptPanelView.ClearView();
                        historyOrder.ReloadItems();
                        historyOrder.setVisible(true);
                }
                
                
                
                //--------------------------------------ORDER HISTORY VIEW BUTTONS--------------------------------------//
                else if(clickEvent.getSource() == historyOrder.homeButton){
                        historyOrder.dispose();
                        catalogFrameView.ReloadItems();
                        catalogFrameView.setVisible(true);
                }else if(clickEvent.getSource() == historyOrder.cartViewButton){
                        historyOrder.dispose();
                        cartFrameView.ReloadItems();
                        cartFrameView.setVisible(true);
                }
                
                
                
                //--------------------------------------EXIT BUTTONS--------------------------------------//
                else if(clickEvent.getSource() == historyOrder.exitButton ||
                        clickEvent.getSource() == cartFrameView.exitButton ||
                        clickEvent.getSource() == catalogFrameView.exitButton ||
                        clickEvent.getSource() == adminSignUpFrameView.exitButton ||
                        clickEvent.getSource() == adminLogInFrameView.exitButton ||
                        clickEvent.getSource() == customerSignUpFrameView.exitButton ||
                        clickEvent.getSource() == customerLogInFrameView.exitButton ||
                        clickEvent.getSource() == homeView.exitButton){//Handles the close btn

                        loginModel.checkSignedIN();
                        System.exit(0);
                }

        }

    }

     
}

