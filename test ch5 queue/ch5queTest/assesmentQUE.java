package ch5queTest;

import ch5queue.node;

public class assesmentQUE {
    public int orderID;
    public String customer;
    public String foodname;
    public int price;
  //  private int counter;

    assesmentQUE(int orderID, String customer, String foodname, int price) {
        this.orderID = orderID;
        this.customer = customer;
        this.foodname = foodname;
        this.price = price;
    }
    public  int counter;

    boolean ismpty() {
        return counter == 0;
    }

    public int getOrderID() {
        return orderID;

    }

    public String getCustomer() {
        return customer;
    }

    public String getFoodname() {
        return foodname;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Order[ " + orderID + " " + customer + " " + foodname + " " + price + " ]";


    }
}