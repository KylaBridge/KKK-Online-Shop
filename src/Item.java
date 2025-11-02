public class Item {

    String category = "";
    String imgPath = "res/item.png";
    String name = "Super Item";
    String price = "0.00";
    String stock = "0";

    public Item(String img, String name, String price, String category, String stock) {

        this.imgPath = img;
        this.name = name;
        this.price = price;
        this.category = category;
        this.stock = stock;
       
        
    }

    public Item(){

    }


}
