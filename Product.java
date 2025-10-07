package task_product;
public class Product {
private int id;
private String name;
private int price;
private int quantity;

// constructor
public Product(int id, String name, int price, int quantity) {
this.id = id;
this.name = name;
this.price = price;
this.quantity = quantity;
}
// setter & getter
public int getId() {
return id;
}

public void setId(int id) {
this.id = id;
}

public String getName() {
return name;
}

public void setName(String name) {
this.name = name;
}

public int getPrice() {
return price;
}

public void setPrice(int price) {
this.price = price;
}

public int getQuantity() {
return quantity;
}

public void setQuantity(int quantity) {
this.quantity = quantity;
}

public void print (){
System.out.println("The Id: "+id);
System.out.println("The Name: "+name);
System.out.println("The Price: "+price);
System.out.println("The Quantity: "+quantity);
System.out.println("--------------------------");
    
}


    
}
