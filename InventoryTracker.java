public class InventoryTracker {

    public void displayInventory() {
        System.out.println("Inventory list...");
    }

    public boolean checkStockLevel(String item, int quantity) {
        return quantity > 0;
    }
}
