import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ItemModel {
    
    File userDatabase = new File("MainDataBase");
    String dataType = "items";
    String itemsFolderPath = "";
    public ItemModel(){
        itemsFolderPath = userDatabase + "\\" + dataType + ".txt";
        readFile("items");
    } 
    boolean readFile(String dataType){
        try {
            FileReader fileReader = new FileReader(itemsFolderPath);
            fileReader.close();

        
        }catch (FileNotFoundException ex) { 
            try {
                FileWriter fileWriter = new FileWriter(itemsFolderPath);
                fileWriter.close();
            } 
            catch (IOException ex1) {
                
            }
        }catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public ArrayList<Item> getItems(){
        ArrayList<Item> items = new ArrayList<Item>();

        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(itemsFolderPath, "rw");
            String line;
            while ((line = randAccessFile.readLine()) != null) {
                if (line.startsWith("img:")) {
                    Item item = new Item();
                    item.imgPath = line.substring(4);
                    item.name = randAccessFile.readLine().substring(5);
                    item.price = randAccessFile.readLine().substring(6);
                    item.category = randAccessFile.readLine().substring(9);
                    item.stock = randAccessFile.readLine().substring(6);
                    
                    items.add(item);
                }
            }
            
            randAccessFile.close();

        }catch (FileNotFoundException ex) {
        } catch (IOException ex) {
        }

        return items;
    }

    boolean addItem(String imgPath, String nameString, String priceString, String category, String stock){
        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(itemsFolderPath, "rw");
            int line = fileCountLine(randAccessFile);
            randAccessFile.writeBytes("img:" + imgPath + "\r\n");
            randAccessFile.writeBytes("name:" + nameString + "\r\n");
            randAccessFile.writeBytes("price:" + priceString + "\r\n");
            randAccessFile.writeBytes("category:" + category + "\r\n");
            if(stock.equals("") || stock.equals(null)){
                stock = "0";
            }
            randAccessFile.writeBytes("stock:" + stock + "\r\n");
            randAccessFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }catch (IOException e) {
            e.printStackTrace();
        }
        return true;
    }
    boolean ModifyItem(Item oldItem, String imgPath, String nameString, String priceString, String category, String stock){
        
        File f = new File(itemsFolderPath);
        // input the file content to the StringBuffer "input"
        try{
            BufferedReader file = new BufferedReader(new FileReader(f));
            StringBuffer inputBuffer = new StringBuffer();
            String line;

        while ((line = file.readLine()) != null) {
            inputBuffer.append(line);
            inputBuffer.append('\n');
        }
        String inputStr = inputBuffer.toString();
        if(stock.equals("") || stock.equals(null)){
            stock = "0";
        }
        String target = "img:" + oldItem.imgPath + "\n" + 
                        "name:" + oldItem.name + "\n" + 
                        "price:" + oldItem.price + "\n" +
                        "category:" + oldItem.category + "\n" +
                        "stock:" + oldItem.stock;

        String replace ="img:" + imgPath + "\r\n" + 
                        "name:" + nameString + "\r\n" + 
                        "price:" + priceString + "\r\n" +
                        "category:" + category + "\r\n" +
                        "stock:" + stock;

        inputStr = inputStr.replace(target, replace);
        FileOutputStream fileOut = new FileOutputStream(f);
        fileOut.write(inputStr.getBytes());
        fileOut.close();

        }catch (IOException e) {
            e.printStackTrace();
        }
        return true;
    }
    boolean DeleteItem(Item item){
        File f = new File(itemsFolderPath);
        // input the file content to the StringBuffer "input"
        try{
            BufferedReader file = new BufferedReader(new FileReader(f));
            StringBuffer inputBuffer = new StringBuffer();
            String line;

        while ((line = file.readLine()) != null) {
            inputBuffer.append(line);
            inputBuffer.append('\n');
        }
        String inputStr = inputBuffer.toString();
        String target = "img:" + item.imgPath + "\n" + 
                        "name:" + item.name + "\n" + 
                        "price:" + item.price + "\n" +
                        "category:" + item.category + "\n" +
                        "stock:" + item.stock;

        String replace = "";

        inputStr = inputStr.replace(target, replace);
        FileOutputStream fileOut = new FileOutputStream(f);
        fileOut.write(inputStr.getBytes());
        fileOut.close();

        }catch (IOException e) {
            e.printStackTrace();
        }
        return true;
    }

    boolean checkItemValidity(String name, String price){
        if(CheckNamePriceValidity(name, price) && !CheckItemNameDuplicate(name)){
            return true;
        }
        return false;
    }
    boolean CheckNamePriceValidity(String name, String price){
        if(name.equals("") || name.equals(null) || price.equals("") || price.equals(null)){
            JOptionPane.showMessageDialog(null, "Please Fill in forms correctly");
            return false;
        }
        return true;
    }

    boolean CheckItemNameDuplicate(String name){//returns true if item name already exists
        RandomAccessFile randAccessFile;
        try {
            randAccessFile = new RandomAccessFile(itemsFolderPath, "rw");
            String line, itemName;
            while ((line = randAccessFile.readLine()) != null) {
                if (line.startsWith("name:")) {
                    itemName = line.substring(5);
                    if(itemName.toLowerCase().equals(name.toLowerCase())){
                        randAccessFile.close();
                        JOptionPane.showMessageDialog(null, "Item Name Already exists!");
                        return true;
                    }
                }
            }
            randAccessFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    int fileCountLine(RandomAccessFile randAccessFile){
        int txtFileLineNum = 0;
        try {
            for(int i = 0;randAccessFile.readLine()!=null;i++){
                txtFileLineNum++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return txtFileLineNum;
    }
    public void takeItemStock(String name, int stockTaken) {
        try {
            RandomAccessFile randAccessFile = new RandomAccessFile(itemsFolderPath, "rw");
            String line, itemName;
            int counter = 0;
            int stockVal = 0;
            closure:
            while ((line = randAccessFile.readLine()) != null) {
                if (line.startsWith("name:")) {
                    itemName = line.substring(5);
                    if(itemName.equals(name)){
                        String stock;
                        while((stock = randAccessFile.readLine()) != null){
                            if(stock.startsWith("stock:")){
                                stockVal = Integer.valueOf(stock.substring(6)) - stockTaken;
                                break closure;
                            }
                            counter++;
                        }
                    }
                }
                counter ++;
            }
            Item item = SearchItem(name);
            ModifyItem(item, item.imgPath, item.name, item.price, item.category, stockVal+"");
            randAccessFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    int SearchItemIndex(String ItemName){
        RandomAccessFile randAccessFile;
        int counter = 0;
        try {
            randAccessFile = new RandomAccessFile(itemsFolderPath, "rw");
            String line;
             while ((line = randAccessFile.readLine()) != null) {
                    if (line.startsWith("name:")) {
                        String itemname = line.substring(5);
                        if(itemname.equals(ItemName)){
                            randAccessFile.close();
                            counter--;
                            return counter;
                        }
                    }
                    counter++;
             }

            randAccessFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return -1;
    }
    Item SearchItem(String ItemName){
        RandomAccessFile randAccessFile;
        try {
            randAccessFile = new RandomAccessFile(itemsFolderPath, "rw");
            String line;
            while ((line = randAccessFile.readLine()) != null) {
                outer:
                    if (line.startsWith("img:")) {
                        Item item = new Item();
                        item.imgPath = line.substring(4);
                        item.name = randAccessFile.readLine().substring(5);
                        if(!item.name.equals(ItemName)){
                            break outer;
                        }
                        item.price = randAccessFile.readLine().substring(6);
                        item.category = randAccessFile.readLine().substring(9);
                        item.stock = randAccessFile.readLine().substring(6);
                        randAccessFile.close();
                        return item;
                    }
                }
                randAccessFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
                e.printStackTrace();
            }
            
            
        return null;
    }
}

