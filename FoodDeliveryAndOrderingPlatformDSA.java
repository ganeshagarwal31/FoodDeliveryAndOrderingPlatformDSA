import java.util.*;

public class FoodDeliveryAndOrderingPlatformDSA {

    static Scanner sc = new Scanner(System.in);

    // CO4 – HashMap for menu
    static HashMap<String,Integer> menu = new HashMap<>();

    // Cart using Stack
    static Stack<String> cart = new Stack<>();

    // CO3 – Queue for orders
    static Queue<String> orderQueue = new LinkedList<>();

    // CO2 – LinkedList for order history
    static LinkedList<String> orderHistory = new LinkedList<>();


    // Load 30 dishes
    static void loadMenu(){

        menu.put("Margherita Pizza",250);
        menu.put("Farmhouse Pizza",320);
        menu.put("Chicken Pizza",350);
        menu.put("Paneer Pizza",300);

        menu.put("Veg Burger",120);
        menu.put("Chicken Burger",150);
        menu.put("Cheese Burger",170);

        menu.put("Veg Biryani",200);
        menu.put("Chicken Biryani",280);
        menu.put("Mutton Biryani",350);

        menu.put("Paneer Butter Masala",220);
        menu.put("Butter Chicken",260);
        menu.put("Dal Tadka",180);

        menu.put("Veg Fried Rice",160);
        menu.put("Chicken Fried Rice",200);

        menu.put("Hakka Noodles",170);
        menu.put("Chicken Noodles",210);

        menu.put("Pasta Alfredo",230);
        menu.put("Pasta Arrabiata",220);

        menu.put("Masala Dosa",120);
        menu.put("Plain Dosa",100);
        menu.put("Idli Sambar",90);
        menu.put("Vada Sambar",100);

        menu.put("French Fries",110);
        menu.put("Garlic Bread",140);

        menu.put("Ice Cream",80);
        menu.put("Chocolate Brownie",120);

        menu.put("Cold Coffee",150);
        menu.put("Mango Shake",130);
        menu.put("Fresh Lime Soda",90);
    }


    // Show menu
    static void showMenu(){

        System.out.println("\n------ FOOD MENU ------");

        for(String item : menu.keySet()){
            System.out.println(item + " : Rs " + menu.get(item));
        }
    }


    // CO1 – Search food
    static void searchFood(){

        sc.nextLine();

        System.out.println("Enter food to search:");
        String search = sc.nextLine();

        boolean found=false;

        for(String item : menu.keySet()){

            if(item.toLowerCase().contains(search.toLowerCase())){
                System.out.println(item + " : ₹" + menu.get(item));
                found=true;
            }
        }

        if(!found)
            System.out.println("Food not found");
    }


    // Add to cart
    static void addToCart(){

        sc.nextLine();

        System.out.println("Enter food name to add:");
        String food = sc.nextLine();

        if(menu.containsKey(food)){

            cart.push(food);
            System.out.println(food + " added to cart");

        } else{
            System.out.println("Item not in menu");
        }
    }


    // View cart
    static void viewCart(){

        if(cart.isEmpty()){
            System.out.println("Cart is empty");
            return;
        }

        System.out.println("\nYour Cart:");

        for(String item : cart){
            System.out.println(item + " ₹" + menu.get(item));
        }
    }


    // Undo last item
    static void undoCart(){

        if(cart.isEmpty()){
            System.out.println("Cart empty");
            return;
        }

        String removed = cart.pop();
        System.out.println("Removed: " + removed);
    }


    // Place order
    static void placeOrder(){

        if(cart.isEmpty()){
            System.out.println("Cart empty");
            return;
        }

        int total = 0;
        String order="";

        for(String item : cart){

            total += menu.get(item);
            order += item + ", ";
        }

        System.out.println("Total Bill: Rs" + total);

        orderQueue.add(order);

        orderHistory.add(order);

        cart.clear();

        System.out.println("Order placed successfully!");
    }


    // Process orders
    static void processOrders(){

        if(orderQueue.isEmpty()){
            System.out.println("No orders in queue");
            return;
        }

        String order = orderQueue.poll();

        System.out.println("Processing order: " + order);
    }


    // Order history
    static void showHistory(){

        if(orderHistory.isEmpty()){
            System.out.println("No past orders");
            return;
        }

        System.out.println("\nOrder History:");

        for(String o : orderHistory){
            System.out.println(o);
        }
    }



    public static void main(String[] args) {

        loadMenu();

        while(true){

            System.out.println("\n--- ONLINE FOOD ORDERING SYSTEM ---");

            System.out.println("1. Show Menu");
            System.out.println("2. Search Food");
            System.out.println("3. Add to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Undo Last Item");
            System.out.println("6. Place Order");
            System.out.println("7. Process Orders");
            System.out.println("8. Order History");
            System.out.println("9. Exit");

            int choice = sc.nextInt();

            switch(choice){

                case 1: showMenu(); break;

                case 2: searchFood(); break;

                case 3: addToCart(); break;

                case 4: viewCart(); break;

                case 5: undoCart(); break;

                case 6: placeOrder(); break;

                case 7: processOrders(); break;

                case 8: showHistory(); break;

                case 9: System.exit(0);

                default: System.out.println("Invalid choice");
            }
        }
    }
}