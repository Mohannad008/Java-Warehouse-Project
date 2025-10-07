package task_product;
import java.util.Scanner;
import java.util.ArrayList;
public class Task_Product {
public static void main(String[] args) {
Scanner s = new Scanner(System.in);
int n; // we will use it later
ArrayList <Product> products = new ArrayList <>();
products.add(new Product (1,"wheat",50,30));
products.add(new Product (2,"rice",80,30));
products.add( new Product (3,"oil",40,30));
products.add(new Product (4,"suger",90,30));
products.add(new Product (5,"soap",20,30));     //Products
products.add(new Product (6,"shampo",15,30));
products.add(new Product (7,"eggs",10,30));
products.add(new Product (8,"beans",30,30));
products.add(new Product (9,"milk",25,30));
products.add(new Product (10,"tea",20,30));
boolean state = true; // to make loop
while (state) {   // the interface     
System.out.println("1.Add new product");    
System.out.println("2.pull from depot"); 
System.out.println("3.Edit information from specific product");  
System.out.println("4.Delet product from the depot"); 
System.out.println("5.Research from product in depot"); 
System.out.println("6.Show the data from depot "); 
System.out.println("7.Exit"); 

System.out.println("Input the number of process: "); 
int choice = s.nextInt();
switch (choice){
    case 1:
        System.out.println("Input the id of product: ");
        int id = s.nextInt();
        System.out.println("Input the name of product: ");
        String name = s.next();
        System.out.println("Input the price of product: ");
        int price = s.nextInt();
        System.out.println("Input the quantity of product: ");
        int quantity = s.nextInt();
        n = 0;
        for (Product p :products){
         if (p.getId() == id){ //check for id
              n = 1;
             break;
         }
        }
        if (n == 1){
        products.add(new Product (id , name , price , quantity));
        System.out.println("Process Sucssseful");
        break;
        }   
        else if (n == 0){
        System.out.println("Product number already exists"); 
        break;
        }
    case 2:
 
    System.out.println("Input the id of product: "); 
    int nom = s.nextInt(); // id
    for (Product p : products){
    if (p.getId() == nom)
    p.print();
    System.out.println("QUANTITY YPU WANT PULL: ");  
    int pullqty = s.nextInt(); // pull of quantity
    if (p.getQuantity() >= pullqty){
        pullqty = p.getQuantity() - pullqty;
        p.setQuantity(pullqty);
        p.print();
        break;
    }
    else
            System.out.println("QTY DONT ENOUGH");
            break;
    }
break;
        
    case 3:
      n = 0;
      System.out.println("INPUT THE ID OF NUMBER: ");
      int eid = s.nextInt(); // id
      for (Product p : products){
          if (p.getId() == eid){
          n = 1;  
          break;
       }
      }
      if (n == 1){
      System.out.println("1.Edit id ");
      System.out.println("2.Edit name "); // another interfacee
      System.out.println("3.Edit price ");
      System.out.println("4.Edit quantity");  
      int ch = s.nextInt();
      for (Product p : products){ //check again
          if (p.getId() == eid){
             
             if (ch == 1){
                 System.out.println("INPUT THE NEW ID: ");
                 int newid = s.nextInt();
                 p.setId(newid);
                 System.out.println("ADDED");
                 break;
             }
             else  if (ch == 2){
                 System.out.println("INPUT THE NEW NAME: ");
                 String newname = s.next();
                 p.setName(newname);
                 System.out.println("ADDED");
                 break;
             }
             else  if (ch == 3){
                 System.out.println("INPUT THE NEW PRICE: ");
                 int newprice = s.nextInt();
                 p.setPrice(newprice);
                 System.out.println("ADDED");
                 break;
             }
              else if (ch == 4){
                 System.out.println("INPUT THE NEW QUANTITY: ");
                 int newquantity = s.nextInt();
                 p.setQuantity(newquantity);
                 System.out.println("ADDED");
                 break;
             }
            
      }
      }
      }
      else if (n == 0)
         System.out.println("The id number didnit found");
         break;
        
    case 4:
        n = 0;
        System.out.println("Input the id of product you want remove it: "); 
        int nm = s.nextInt(); //id
        for (Product p : products){
          if (p.getId() == nm){
           products.remove(p);
           n = 1;
           break;
          }
        }
        if (n == 0)
        System.out.println("The id number didnit found");
        else if (n == 1)
        System.out.println("Process Sucssseful");
        break;
        
         case 5:
           n = 0;
          System.out.println("Input the id of product: "); 
          int num = s.nextInt(); //id
          for (Product p : products){
          if (p.getId() == num){
           p.print();
           n = 1;
           break;
          }
          }
          if (n == 0 )
          System.out.println("The id number didnit found");  
          break;
                
    case 6:
        
        for (Product p : products)
            p.print();
         break;
           
    case 7:
        System.out.println("Are you sure yes/no: ");
        String agree =  s.next();
        if (agree.equalsIgnoreCase("yes")){ // to check the word 
          System.out.println("Exit Sucssesful");
          state = false; //close
        }
        else 
            break;      
}
}
}
    
}
