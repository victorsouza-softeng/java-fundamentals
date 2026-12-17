public class InventoryCalculator {
    public static void main(String[] args) {
        int productStock = 35;
        int productSell = 12;
        int newProduct = 8;
        int capacityBox = 6;

        System.out.println("Current stock: " + (productStock - productSell + newProduct));
        System.out.println("Full box: " + ((productStock - productSell + newProduct) / capacityBox));
        System.out.println("Remaining products: " + ((productStock - productSell + newProduct) % capacityBox));
    }
}
