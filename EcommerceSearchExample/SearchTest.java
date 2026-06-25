public class SearchTest{
    public static void main(String[] args){
        Product[] products={
            new Product(1,"Laptop","Electronics"),
            new Product(2,"Phone","Electronics"),
            new Product(3,"Shoes","Fashion")
        };
        String search="Phone";
        for(Product p:products){
            if(p.productName.equals(search)){
                System.out.println(
                    "Found: "+p.productName
                );
                return;
            }
        }
        System.out.println("Not Found");
    }
}