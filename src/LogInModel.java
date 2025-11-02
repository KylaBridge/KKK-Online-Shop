import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JOptionPane;

public class LogInModel {

    File userDatabase = new File("MainDataBase");
    int txtFileLineNum;
    String username, password, email, uid;
    boolean staySignedIn = false;

    public LogInModel(){
        createFolder();
    }

    void createFolder(){
        if (!userDatabase.exists())
            userDatabase.mkdirs(); 
    }
    boolean checkCurrentUserFile(){
        try {
            FileReader fileReader = new FileReader(userDatabase + "\\" + "curruser" + "Log-ins.txt");
            fileReader.close();
            return true;

        }catch (FileNotFoundException ex) {
        }catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
    boolean checkCurrentUser(){
        if(checkCurrentUserFile()){
            try {
                RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + "curruser" + "Log-ins.txt", "rw");
                if(randAccessFile.readLine()!=null){
                    randAccessFile.close();
                    return true;
                }
            
                randAccessFile.close();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        
        return false;
    }
    String getCurrentUser(){
        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + "curruser" + "Log-ins.txt", "rw");
            String line;
            while ((line = randAccessFile.readLine()) != null) {
                if (line.startsWith("Username:")) {
                    username = line.substring(9);
                    password = randAccessFile.readLine().substring(9);
                    email = randAccessFile.readLine().substring(6);
                    uid = randAccessFile.readLine().substring(4);
                    if(randAccessFile.readLine().substring(11).equals("1")){
                        staySignedIn = true;
                    }
                    else staySignedIn = false;
                }
            }
            randAccessFile.close();
            return username;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }
    void setCurrentUser(boolean staySignedIn){
        readFile("curruser");
        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + "curruser" + "Log-ins.txt", "rw");
            randAccessFile.writeBytes("Username:" + username + "\r\n");
            randAccessFile.writeBytes("Password:" + password + "\r\n");
            randAccessFile.writeBytes("Email:" + email + "\r\n");
            randAccessFile.writeBytes("UID:" + uid + "\r\n");
            if(staySignedIn){
                randAccessFile.writeBytes("staysignin:" + 0);
            }
            else randAccessFile.writeBytes("staysignin:" + 1);
            randAccessFile.close();
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    boolean readFile(String dataType){
        String folderPath = userDatabase + "\\" + "Log-ins.txt";
        if(dataType.equals("curruser")){
            folderPath = userDatabase + "\\" + "curruserLog-ins.txt";
        }
        try {
            FileReader fileReader = new FileReader(folderPath);
            fileReader.close();

        }catch (FileNotFoundException ex) { 
            try {
                FileWriter fileWriter = new FileWriter(folderPath);
                fileWriter.close();
            } 
            catch (IOException ex1) {
                Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex1);
            }
        }catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return false;
    }
    
    boolean addData(String user, String pswd, String email, boolean isAdmin){
       
        if (isFieldEmpty(email, "Email") || isFieldEmpty(user, "Username") || isFieldEmpty(pswd, "Password")) {
            return false;
        }

        if (!emailValidation(email)) {
            return false;
        }

        if(credentialsChecker(user, pswd, false)){
            JOptionPane.showMessageDialog(null, "Email Already exists!");
            return false;
        }  
     

        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + "Log-ins.txt", "rw");
            for(int i=0;i<txtFileLineNum;i++){
                randAccessFile.readLine();
            }
            if(txtFileLineNum>0){
            randAccessFile.writeBytes("\r\n");
            randAccessFile.writeBytes("\r\n");
            }

            randAccessFile.writeBytes("Username:" + user + "\r\n");
            randAccessFile.writeBytes("Password:" + pswd + "\r\n");
            randAccessFile.writeBytes("Email:" + email + "\r\n");
            generateUID();
            randAccessFile.writeBytes("UID:" + uid + "\r\n");

            addAccountFolder(isAdmin);
            
            randAccessFile.close();

        } catch (FileNotFoundException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return true;
    }

    void addAccountFolder(boolean isAdmin){
        // RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + dataType + "Log-ins.txt", "rw");
        File accountFolder = new File(userDatabase + "\\" + "accounts" + "\\" + uid);
        File accountSettingFolder = new File(accountFolder + "\\" + "accsettings");
        File accountOrderHistoryFolder = new File(accountFolder + "\\" + "orderhistory");
        File accountCartFolder = new File(accountFolder + "\\" + "cartfolder");
        accountFolder.mkdirs();
        accountSettingFolder.mkdirs();
        accountOrderHistoryFolder.mkdirs();
        accountCartFolder.mkdir();
        addAccountTextFile(accountSettingFolder.toString(), "settings");
        SetDefualtAccSettings(accountSettingFolder + "\\" + "settings.txt", isAdmin);
        addAccountTextFile(accountOrderHistoryFolder.toString(), "orderhistory");
        addAccountTextFile(accountCartFolder.toString(), "cart");
    }
    void addAccountTextFile(String folderpath, String filename){
        try {
            FileReader fileReader = new FileReader(folderpath + "\\" + filename + ".txt");
            fileReader.close();
        }catch (FileNotFoundException ex) { 
            try {
                FileWriter fileWriter = new FileWriter(folderpath + "\\" + filename + ".txt");
                fileWriter.close();
            } 
            catch (IOException ex1) {
                Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex1);
            } 
        }catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        RandomAccessFile randAccessFile;
        try {
            randAccessFile = new RandomAccessFile(folderpath + "\\" + filename + ".txt", "rw");
            randAccessFile.close();
        } catch (FileNotFoundException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    void SetDefualtAccSettings(String folderPath, boolean isAdmin){
        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(folderPath, "rw");
            if(isAdmin){
                randAccessFile.writeBytes("admin:1");
            }else{
                randAccessFile.writeBytes("admin:0");
            }
            randAccessFile.close();
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        };
    }

    String generateUID(){
        String uid;
        do{
            uid = java.time.LocalTime.now().toString();
        }while(uidChecker(uid));
        return this.uid = uid.replace(":", "").replace(".", "");
    }
    boolean uidChecker(String uid){
        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + "Log-ins.txt", "rw");
            String line;
            while ((line = randAccessFile.readLine()) != null) {
                if (line.startsWith("UID:")) {
                    if (line.substring(4).equals(uid)) {
                        return true;
                    }
                }
            }
            
            randAccessFile.close();
            return false;

        }catch (FileNotFoundException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    String generateOrderUID(){
        String uid;
        do{
            uid = java.time.LocalTime.now().toString();
        }while(orderuidChecker(uid));
        return this.uid = uid.replace(":", "").replace(".", "");
    }
    boolean orderuidChecker(String uid){
        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(GetAccountOrderHistoryPath(), "rw");
            String line;
            while ((line = randAccessFile.readLine()) != null) {
                if (line.startsWith("UID:")) {
                    if (line.substring(4).equals(uid)) {
                        return true;
                    }
                }
            }
            
            randAccessFile.close();
            return false;

        }catch (FileNotFoundException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    boolean credentialsChecker(String user, String pswd, boolean isAlsoEmail){
        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + "Log-ins.txt", "rw");
            String line;
            while ((line = randAccessFile.readLine()) != null) {
                if (line.startsWith("Username:")) {
                    username = line.substring(9);
                    password = randAccessFile.readLine().substring(9);
                    email = randAccessFile.readLine().substring(6);
                    uid = randAccessFile.readLine().substring(4);
                    if (user.equals(username) || user.equals(email)) {
                        randAccessFile.close();
                        return true;
                    }
                }
            }
            randAccessFile.close();
            return false;

        }catch (FileNotFoundException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    boolean dataChecker(String user, String pswd, boolean isAdmin, boolean staysignedin){

        if (isFieldEmpty(user, "Username") || isFieldEmpty(pswd, "Password")) {
            return false;
        }
        boolean userExists = credentialsChecker(user, pswd, true);
            
            if (userExists) {
                if (pswd.equals(password)) {
                    if(isUserAdmin(uid) != isAdmin){
                        JOptionPane.showMessageDialog(null, "Log in was NOT successful");
                        return false;
                    }
                    JOptionPane.showMessageDialog(null, "Log in Successful");
                    setCurrentUser(staysignedin);
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect password or email");
                }
            }
            else{
                JOptionPane.showMessageDialog(null, "Account not existing. Please sign up!");
            }
        return false;

    
    }
//------------------------------------------------------------------------------------------------- 
    boolean emailValidation(String email){

        String emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        if (!email.matches(emailPattern)) {
            JOptionPane.showMessageDialog(null, "Please input a valid email!");
            return false;
        }
    
        return true;
    }

    boolean isFieldEmpty(String field, String fieldName) {
        if (field.isEmpty()) {
            JOptionPane.showMessageDialog(null, fieldName + " cannot be empty!");
            return true;
        }
        return false;
    }

    boolean isUserAdmin(String UID){
        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + "accounts" + "\\" + uid + "\\accsettings\\settings.txt", "rw");
            String line;
            while ((line = randAccessFile.readLine()) != null) {
                if (line.startsWith("admin:")) {
                    String setting = line.substring(6);
                    randAccessFile.close();
                    if (setting.equals("0")) {
                        return false;
                    }
                    else{
                        return true;
                    }
                }
            }
            randAccessFile.close();
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return false;
    }

//----------------------------------------------------------------------------------------------------
    void fileCountLine(){
        try {
            txtFileLineNum = 0;
            RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + "Log-ins.txt", "rw");
            for(int i = 0;randAccessFile.readLine()!=null;i++){
                txtFileLineNum++;
            }
            randAccessFile.close();

        } catch (FileNotFoundException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
                
        }
    }

    void fileCountLine(String folderPathString){
        try {
            txtFileLineNum = 0;
            RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + "Log-ins.txt", "rw");
            for(int i = 0;randAccessFile.readLine()!=null;i++){
                txtFileLineNum++;
            }
            randAccessFile.close();

        } catch (FileNotFoundException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(LogInModel.class.getName()).log(Level.SEVERE, null, ex);
                
        }
    }

    boolean logout(){
        if(checkCurrentUser()){
            File curruser = new File(userDatabase + "\\" + "curruser" + "Log-ins.txt");
            if(curruser.delete()){
                return true;
            }
        }
        return false;
    }

    void checkSignedIN(){
        if(!checkCurrentUser()){
            return;
        }
        getCurrentUser();
        if(staySignedIn){
            File curruser = new File(userDatabase + "\\" + "curruser" + "Log-ins.txt");
            curruser.delete();
        }
    }

    void AddtoOrderHistoy(String itemName, int quantity, String price, String orderType, String address, String reciever){
        getCurrentUser();
        try {
            
            RandomAccessFile randAccessFile = new RandomAccessFile(GetAccountOrderHistoryPath(),"rw");
            Random rand = new Random();
            Calendar cal = Calendar.getInstance();
            Date date = new Date();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            String dateOrderStr = formatter.format(date);
            cal.setTime(date);
            cal.add(Calendar.DAY_OF_MONTH, rand.nextInt(5));
            String arrDateStr = formatter.format(cal.getTime());

            String line;
            while ((line = randAccessFile.readLine()) != null) {
            }
            randAccessFile.writeBytes("UID:" + generateOrderUID() + "\r\n");
            randAccessFile.writeBytes("ItemName:" + itemName + "\r\n");
            randAccessFile.writeBytes("quantity:" + quantity + "\r\n");
            randAccessFile.writeBytes("price:" + price + "\r\n");
            randAccessFile.writeBytes("OrderType:" + orderType + "\r\n");
            randAccessFile.writeBytes("dateOfOrder:" + dateOrderStr + "\r\n");
            randAccessFile.writeBytes("expectedArrival:" + arrDateStr + "\r\n");
            randAccessFile.writeBytes("recieved:" + 0 + "\r\n");
            randAccessFile.writeBytes("address:" + address + "\r\n");
            randAccessFile.writeBytes("address:" + reciever + "\r\n");
            randAccessFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }catch (IOException e) {
            e.printStackTrace();
        }
    }

    void AddToCart(String itemName, int quantity){
        getCurrentUser();
        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(userDatabase + "\\" + "accounts\\" + uid + "\\cartfolder\\cart.txt", "rw");
            String line;
            while ((line = randAccessFile.readLine()) != null) {
                if(line.startsWith("ItemName:") && itemName.equals(line.substring(9))){
                    randAccessFile.writeBytes("quantity:" + quantity + "\r\n");
                    randAccessFile.close();
                    return;
                }
            }
            randAccessFile.writeBytes("ItemName:" + itemName + "\r\n");
            randAccessFile.writeBytes("quantity:" + quantity + "\r\n");
            randAccessFile.close();
            JOptionPane.showMessageDialog(null, itemName + " is added to cart", "ADDED TO CART!", JOptionPane.INFORMATION_MESSAGE);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
                e.printStackTrace();
            }

    }
    ArrayList<Order> GetOrders(){
        ArrayList<Order> orders = new ArrayList<Order>();
        getCurrentUser();
        RandomAccessFile randAccessFile;

        try {
            randAccessFile = new RandomAccessFile(GetAccountOrderHistoryPath(),"rw");
            String line;
            while ((line = randAccessFile.readLine()) != null) {
                if(line.startsWith("UID:")){
                    String uidString = line.substring(4);
                    String itemName = randAccessFile.readLine().substring(9);
                    String quantity = randAccessFile.readLine().substring(9);
                    String price = randAccessFile.readLine().substring(6);
                    String orderType = randAccessFile.readLine().substring(10);
                    String arrivalOrder = randAccessFile.readLine();
                    arrivalOrder = randAccessFile.readLine().substring(16);
                    String recieved = randAccessFile.readLine().substring(9);
                    String address = randAccessFile.readLine().substring(8);
                    String reciever = randAccessFile.readLine().substring(8);
                    if(recieved.equals("0")){
                        Order ord = new Order(uidString, itemName, quantity, price, orderType, arrivalOrder, address, reciever);
                        orders.add(ord);
                    }
                }
            }
            randAccessFile.close();
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return orders;
    }
    void ReciveOrder(String UID){
        getCurrentUser();
        RandomAccessFile randAccessFile;
        try {
            randAccessFile = new RandomAccessFile(GetAccountOrderHistoryPath(),"rw");
            String line;
            outer:
            while ((line = randAccessFile.readLine()) != null) {
                if(line.startsWith("UID:") && line.substring(4).equals(UID)){
                    String line1;
                    while((line1 = randAccessFile.readLine()) != null){
                        if(line1.startsWith("expectedArrival:")){
                            randAccessFile.writeBytes("recieved:" + 1);
                            break outer;
                        }
                    }
                }
            }
            randAccessFile.close();
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    ArrayList<String> GetHistoryItems(){
        ArrayList<String> itemStrings = new ArrayList<String>();
        getCurrentUser();
        RandomAccessFile randAccessFile;
        try {
            randAccessFile = new RandomAccessFile(GetAccountOrderHistoryPath(),"rw");String line;
            while ((line = randAccessFile.readLine()) != null) {
                    if(line.startsWith("ItemName:")){
                        itemStrings.add(line.substring(9));
                    }
            }
            randAccessFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
                e.printStackTrace();
        }
        return itemStrings;
            
    }

    String GetAccountCartPath(){
        getCurrentUser();
        return userDatabase + "\\" + "accounts\\" + uid + "\\cartfolder\\cart.txt";
    }
    String GetAccountOrderHistoryPath(){
        getCurrentUser();
        return userDatabase + "\\" + "accounts\\" + uid + "\\orderhistory\\orderhistory.txt";
    }

    void addAddressAndMobile(String address, String mobile, String name) {
        if (checkCurrentUser()) {
            String folderPath = userDatabase + "\\" + "accounts" + "\\" + uid + "\\accsettings";
            String filePath = folderPath + "\\" + "settings.txt";
            try {
                FileWriter fileWriter = new FileWriter(filePath, true);
                fileWriter.write("\r\n" + "Address:" + address + "\r\n");
                fileWriter.write("Mobile:" + mobile + "\r\n");
                fileWriter.write("Receiver:" + name + "\r\n");
                fileWriter.close();
                JOptionPane.showMessageDialog(null, "Address, name of receiver, and mobile number added successfully!");
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Failed to add address and mobile number.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "No user is currently logged in.");
        }
}
}
