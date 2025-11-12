
/**
 *
 * @author Praveen
 */

  
    // 1. Single Responsibility Principle (SRP)
class Book {
    private String title;
    private double cost;
    public Book(String title, double cost) {
        this.title = title;
        this.cost = cost;
    }
    public String getTitle() { return title; }
    public double getCost() { return cost; }
}
class ReceiptGenerator {
    public void generateReceipt(Book book) {
        System.out.println("Receipt for: " + book.getTitle());
        System.out.println("Total Amount: $ " + book.getCost());
    }
}
// 2. Open/Closed Principle (OCP)
abstract class Transaction {
    public abstract void processTransaction(double amount);
}
class CashTransaction extends Transaction {
    public void processTransaction(double amount) {
        System.out.println("Processed $ " + amount + " via Cash.");
    }
}
class CreditTransaction extends Transaction {
    public void processTransaction(double amount) {
        System.out.println("Processed $ " + amount + " via Credit Card.");
    }
}
// 3. Liskov Substitution Principle (LSP)
class Shipping {
    public void ship(String item) {
        System.out.println("Shipping " + item + " using standard shipping.");
    }
}
class PriorityShipping extends Shipping {
    @Override
    public void ship(String item) {
        System.out.println("Shipping " + item + " using priority shipping!");
    }
}
// 4. Interface Segregation Principle (ISP)
interface Purchasable {
    void makePurchase();
}
interface Refundable {
    void processRefund();
}
class DigitalPurchase implements Purchasable, Refundable {
    public void makePurchase() {
        System.out.println("Purchase completed successfully!");
    }
    public void processRefund() {
        System.out.println("Refund processed successfully!");
    }
}
// 5. Dependency Inversion Principle (DIP)
interface AlertService {
    void notify(String message);
}
class MailAlert implements AlertService {
    public void notify(String message) {
        System.out.println("Mail alert: " + message);
    }
}
class TextAlert implements AlertService {
    public void notify(String message) {
        System.out.println("Text alert: " + message);
    }
}
class PurchaseHandler {
    private AlertService alertService;
    public PurchaseHandler(AlertService alertService) {
        this.alertService = alertService;
    }
    public void finalizePurchase(String item) {
        alertService.notify("Your purchase of " + item + " has been finalized!");
    }
}
// MAIN CLASS
public class SolidExample {
    public static void main(String[] args) {
        System.out.println(" SOLID Principles Demonstration ");
        // SRP
        Book b = new Book("Java Fundamentals", 45.99);
        ReceiptGenerator receipt = new ReceiptGenerator();
        receipt.generateReceipt(b);
        // OCP
        Transaction transaction = new CreditTransaction();
        transaction.processTransaction(b.getCost());
        // LSP
        Shipping shipping = new PriorityShipping();
        shipping.ship(b.getTitle());
        // ISP
        DigitalPurchase purchase = new DigitalPurchase();
        purchase.makePurchase();
        // DIP
        AlertService alert = new TextAlert();
        PurchaseHandler handler = new PurchaseHandler(alert);
        handler.finalizePurchase(b.getTitle());
        System.out.println(" End of Demonstration ");
    }
}

