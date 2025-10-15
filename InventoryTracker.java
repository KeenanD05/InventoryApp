public class InventoryTracker {

    public void displayInventory() {
        System.out.println("Inventory list...");
    }

    public boolean checkStockLevel(String item, int quantity) {
        return quantity > 0;
    }

    // I accidentally added this method before committing so I will keep it
    public void alertLowStock(String item, int quantity) {
        if (quantity < 5) {
            System.out.println("Low stock alert for " + item);
        }
    }
}
