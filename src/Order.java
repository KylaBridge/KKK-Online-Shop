public class Order {

    String UID = "";
    String itemName = "Item Super Malupet duper extra";
    int quantity = 1;
    int price = 100;
    String orderType = "";
    String dateArrival = "Bukas na to Par";
    String address = "bahay";
    String reciever = "reciever";

    public Order(){}
    public Order(String UID, String itemName, String quantity, String price, String orderType, String dateArrival, String address, String reciever){
        this.UID = UID;
        this.itemName = itemName;
        this.quantity = Integer.valueOf(quantity);
        price = price.replace(",", "");
        price = price.replace(" ", "");
        this.price = Integer.valueOf(price);
        this.orderType = orderType;
        this.dateArrival = dateArrival;
        this.address = address;
        this.reciever = reciever;
    }
}
