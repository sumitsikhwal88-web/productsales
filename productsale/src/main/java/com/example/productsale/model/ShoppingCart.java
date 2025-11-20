package com.example.productsale.model;

public class ShoppingCart {
    float shoppingCost;
    int noOfHighEndPhone;
    int noOfMidRangePhone;
    int noOfLaptop;

    public float getShoppingCost() {
        return shoppingCost;
    }

    public void setShoppingCost(float shoppingCost) {
        this.shoppingCost = shoppingCost;
    }

    public int getNoOfLaptop() {
        return noOfLaptop;
    }

    public void setNoOfLaptop(int noOfLaptop) {
        this.noOfLaptop = noOfLaptop;
    }

    public int getNoOfMidRangePhone() {
        return noOfMidRangePhone;
    }

    public void setNoOfMidRangePhone(int noOfMidRangePhone) {
        this.noOfMidRangePhone = noOfMidRangePhone;
    }

    public int getNoOfHighEndPhone() {
        return noOfHighEndPhone;
    }

    public void setNoOfHighEndPhone(int noOfHighEndPhone) {
        this.noOfHighEndPhone = noOfHighEndPhone;
    }
}
