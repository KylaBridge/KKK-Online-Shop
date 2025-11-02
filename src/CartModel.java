import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;

public class CartModel {
    ArrayList<Item> items;//List of items from the user's cart
    ArrayList<Integer> quantityList;//list of quantity for each item in the cart
    
    public ArrayList<Item> GetItems() {//Gets the list items from the user's cart folder
        items = new ArrayList<>();
        quantityList = new ArrayList<>();
        try {
            RandomAccessFile randomAccess = new RandomAccessFile(new LogInModel().GetAccountCartPath(),"rw");//Gets the text file of the user's cart
            String line;
            while ((line = randomAccess.readLine()) != null) {//Loops through the lines of the user's cart.txt
                    if(line.startsWith("ItemName:")){//Checks if the line is ItemName: in order to get the item name

                        //Creates an Item Object and searches it in the items.txt file database to collect the information about the item
                        Item item = new ItemModel().SearchItem(line.substring(9));

                        items.add(item);//add the created item to the items List

                        //Adds the quantity of the item gathered from the user's cart.txt file to the quantity list
                        quantityList.add(Integer.valueOf(randomAccess.readLine().substring(9)));
                    }
            }
            randomAccess.close();//closes randomaccessfile to avoid bugs and memory leaks
            return items;//returns the list of items collected
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
                e.printStackTrace();
        }
        return null;//Returns null if no such items are found
    }

    public int GetNumberOfCartItems(){
        GetItems();
        return items.size();
    }

    public int GetItemQuantity(Item item){
        return quantityList.get(GetItemIndex(item));
    }
    public int GetItemIndex(Item item){
        int counter = 0;
        for (Item itemi : items) {
            if(itemi.name.equals(item.name)){
                return counter;
            }
            counter++;
        }
        return -1;
    }

    boolean RemoveToCart(Item item){
        GetItems();
        File f = new File(new LogInModel().GetAccountCartPath());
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
        String target = "ItemName:" + item.name + "\n" + 
                        "quantity:" + GetItemQuantity(item);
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
}
