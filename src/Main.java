public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Smartphone");
        products[0].setCategory("Electronics");
        products[0].setPrice(220000);

        products[1] = new Product("Desk", "Furniture", 48000);

        products[2] = new Product();
        products[2].setName("Pen Set");
        products[2].setCategory("Stationery");
        products[2].setPrice(2500);

        products[3] = new Product("Headphones", "Electronics", 32000);
        products[4] = new Product("Water Bottle", "Accessories", 6000);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}
