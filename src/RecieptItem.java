public class RecieptItem {
    String itemName = "";
    int price = 0;
    int quantity = 1;
    public RecieptItem(String itemName, int quantity, int price){//collects only nessasry information from the item to display into the reciept
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }
}
