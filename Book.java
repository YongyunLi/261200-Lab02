//680610786 Yuenyong Rungrueang
public class Book {
    private String title;
    private String author;
    private double price;

    public Book() {
        this("Unknown", "Unknown", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price: " + price + " -> set price to 0.0");
            this.price = 0.0;
        }
    }

    public String getDetails() {
        return "Title: " + this.title + "\nAuthor: " + this.author + "\nPrice: " + this.price;
    }

    public void updatePrice(double newPrice) {
        if (newPrice >= 0) {
            this.price = newPrice;
        } else {
            System.out.println("Invalid price: " + newPrice + " -> price not changed");
        }
    }

    public void applyDiscount(double discountPercent) {
        if (discountPercent > 0.00 && discountPercent < 100.00) {
            this.price = this.price - (this.price * discountPercent / 100.00);
            System.out.println("Discount " + discountPercent + "% applied. New price: " + String.format("%.2f", this.price));
        } else {
            System.out.println("Invalid discount: " + discountPercent + "% (must be more than 0 and less than 100) -> price not changed");
        }
    }
}
