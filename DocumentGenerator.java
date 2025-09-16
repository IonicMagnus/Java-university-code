import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Reader interface for shared Scanner
interface Reader {
    Scanner scanner = new Scanner(System.in);
}

// Abstract Document class
abstract class Document implements Reader {
    protected List<String> content = new ArrayList<>();

    // Template method
    public final void generateDocument() {
        createHeader();
        createBody();
        createFooter();
        printDocument();
    }

    // Common header creation
    protected void createHeader() {
        System.out.print("Enter company name: ");
        String companyName = scanner.nextLine();
        if (companyName.isEmpty()) {
            throw new IllegalArgumentException("Company name cannot be empty.");
        }

        System.out.print("Enter date (DD/MM/YYYY): ");
        String date = scanner.nextLine();
        if (date.isEmpty()) {
            throw new IllegalArgumentException("Date cannot be empty.");
        }

        content.add("=== " + getDocumentType() + " ===");
        content.add("Company: " + companyName);
        content.add("Date: " + date);
    }

    // Abstract body creation
    protected abstract void createBody();

    // Abstract footer creation
    protected abstract void createFooter();

    // Print document content
    protected void printDocument() {
        System.out.println("\n=== Printing Document ===");
        for (String line : content) {
            System.out.println(line);
        }
    }

    // Subclasses provide document-specific metadata
    protected abstract String getDocumentType();
    protected abstract String getPreparedBy();
}

// Invoice class
class Invoice extends Document {
    @Override
    protected void createBody() {
        System.out.print("Enter total amount: ");
        double totalAmount;
        try {
            totalAmount = scanner.nextDouble();
            scanner.nextLine(); // Clear buffer
        } catch (Exception e) {
            throw new IllegalArgumentException("Total amount must be numeric.");
        }
        if (totalAmount <= 0) {
            throw new IllegalArgumentException("Total amount must be positive.");
        }

        content.add("Total Due: €" + totalAmount);
    }

    @Override
    protected void createFooter() {
        content.add(getPreparedBy());
        content.add("Document Type: " + getDocumentType());
        content.add("=========================");
    }

    @Override
    protected String getDocumentType() {
        return "INVOICE";
    }

    @Override
    protected String getPreparedBy() {
        return "Prepared by: AutoDoc System";
    }
}

// Report class
class Report extends Document {
    @Override
    protected void createBody() {
        System.out.print("Enter report summary: ");
        String summary = scanner.nextLine();
        if (summary.isEmpty()) {
            System.out.println("Warning: Summary is empty.");
        }

        content.add("Report Summary: " + summary);
    }

    @Override
    protected void createFooter() {
        content.add(getPreparedBy());
        content.add("=========================");
    }

    @Override
    protected String getDocumentType() {
        return "REPORT";
    }

    @Override
    protected String getPreparedBy() {
        return "Reviewed by: Management Department";
    }
}

// Receipt class
class Receipt extends Document {
    @Override
    protected void createBody() {
        System.out.print("Enter amount paid: ");
        double amountPaid;
        try {
            amountPaid = scanner.nextDouble();
        } catch (Exception e) {
            scanner.nextLine(); // Clear buffer
            throw new IllegalArgumentException("Amount paid must be positive.");
        }
        if (amountPaid <= 0) {
            throw new IllegalArgumentException("Amount paid must be positive.");
        }

        System.out.print("Enter number of items: ");
        int itemsCount;
        try {
            itemsCount = scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Clear buffer
            throw new IllegalArgumentException("Items count must be positive.");
        }
        if (itemsCount <= 0) {
            throw new IllegalArgumentException("Items count must be positive.");
        }

        double pricePerItem;
        try {
            pricePerItem = amountPaid / itemsCount;
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Cannot divide by zero.");
        }

        content.add("Total Paid: €" + amountPaid);
        content.add("Items Purchased: " + itemsCount);
        content.add("Price per Item: €" + pricePerItem);
    }

    @Override
    protected void createFooter() {
        content.add(getPreparedBy());
        content.add("Document Type: " + getDocumentType());
        content.add("=========================");
    }

    @Override
    protected String getDocumentType() {
        return "RECEIPT";
    }

    @Override
    protected String getPreparedBy() {
        return "Prepared by: AutoDoc System";
    }
}

// DocumentGenerator console application
public class DocumentGenerator implements Reader {
    public static void main(String[] args) {
        try {
            System.out.println("Choose document type: (INV) Invoice, (REP) Report, (REC) Receipt");
            String choice = scanner.nextLine();
            Document document;
            switch (choice) {
                case "INV":
                    document = new Invoice();
                    break;
                case "REP":
                    document = new Report();
                    break;
                case "REC":
                    document = new Receipt();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid choice. Exiting.");
            }

            document.generateDocument();
        } catch (IllegalArgumentException e) {
            if (e.getMessage().equals("Invalid choice. Exiting.")) {
                System.out.println(e.getMessage());
            } else {
                System.out.println("Error: " + e.getMessage());
            }
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}