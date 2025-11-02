//AUTHORS: KYLA ROSALDO, KATE ROSALDO, KENT DELA CRUZ
public class App {
    public static void main(String[] args) throws Exception {

        //for Jfilechooser to work
        System.setProperty("java.util.Arrays.useLegacyMergeSort", "true");

        HomeFrameView homeView = new HomeFrameView();
        CustomerLogInFrameView customerLogInFrameView = new CustomerLogInFrameView();
        CustomerSignUpFrameView customerSignUpFrameView = new CustomerSignUpFrameView();
        AdminLogInFrameView adminLogInFrameView = new AdminLogInFrameView();
        AdminSignUpFrameView adminSignUpFrameView = new AdminSignUpFrameView();
        CatalogFrameView catalogFrameView = new CatalogFrameView();
        LogInModel userModel = new LogInModel();
        CartFrameView cartFrameView = new CartFrameView();
        CartModel cartModel = new CartModel();
        HistoryOrder historyOrder = new HistoryOrder();
        UserSettingView userSettingView = new UserSettingView();
        new Controller(homeView, customerLogInFrameView, customerSignUpFrameView, adminLogInFrameView, adminSignUpFrameView, catalogFrameView, userModel, cartFrameView, cartModel, historyOrder, userSettingView);
        
    }
}
