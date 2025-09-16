import java.util.ArrayList;
import java.util.List;

public class Product{
    private String productName;
    private long price;
    private boolean inStock;
    private List<String> tags;

    // default constructor
    public Product(){
        this.productName = "Unknown";
        this.price = 0;
        this.inStock = false;
        this.tags = new ArrayList<>();
    }

    // only name
    public Product(String name){
        this.productName = name != null ? name : "Unkown";
        this.price = 0;
        this.inStock = false;
        this.tags = new ArrayList<>();
    }

    // name + price
    public Product(String name, int price){
        this.productName = name != null ? name : "Unkown";
        this.price = price;
        this.inStock = false;
        this.tags = new ArrayList<>();
    }

    // all
    public Product(String name, int price, boolean inStock, List<String> tags){
        this.productName = name != null ? name : "Unkown";
        this.price = price;
        this.inStock = inStock;
        this.tags = tags;
    }



}