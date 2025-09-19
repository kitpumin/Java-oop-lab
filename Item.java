public class Item {
    // 1. private float price variable
    private float price;
    
    // 2. constructor that sets price to 0
    public Item() {
        this.price = 0.0f;
    }
    
    // 3. getPrice() method that returns price
    public float getPrice() {
        return price;
    }
    
    // 4. setPrice(float p) method that updates price
    public void setPrice(float p) {
        this.price = p;
    }
}
