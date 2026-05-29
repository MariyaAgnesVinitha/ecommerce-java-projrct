package view;

public class ProductView {

    public void showMenu() {

        System.out.println("\n===== E-COMMERCE SYSTEM =====");

        System.out.println("101. T-Shirt - Rs.500");
        System.out.println("102. Frock - Rs.1200");
        System.out.println("103. Watch - Rs.2500");
        System.out.println("104. Sunglasses - Rs.1500");
        System.out.println("105. Makeup Kit - Rs.3000");
        System.out.println("106. Hoodie - Rs.2000");
        System.out.println("107. Pant - Rs.1800");
        System.out.println("108. Kids Dress - Rs.1300");

        System.out.println("0. Exit");

        System.out.print("\nEnter Product ID: ");
    }

    public void showMessage(String msg) {

        System.out.println(msg);
    }
}
