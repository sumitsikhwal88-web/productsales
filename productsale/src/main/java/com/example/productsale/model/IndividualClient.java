package com.example.productsale.model;

public class IndividualClient {
    int clientId;
    String firstName;
    String lastName;
    float costHighEndPhone = 1500;
    float costMidRangePhone = 800;
    float costLaptop = 1200;
    int noOfHighEndPhone;
    int noOfMidRangePhone;
    int noOfLaptop;

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public float getCostHighEndPhone() {
        return costHighEndPhone;
    }

    public void setCostHighEndPhone(float costHighEndPhone) {
        this.costHighEndPhone = costHighEndPhone;
    }

    public float getCostMidRangePhone() {
        return costMidRangePhone;
    }

    public void setCostMidRangePhone(float costMidRangePhone) {
        this.costMidRangePhone = costMidRangePhone;
    }

    public float getCostLaptop() {
        return costLaptop;
    }

    public void setCostLaptop(float costLaptop) {
        this.costLaptop = costLaptop;
    }

    public int getNoOfHighEndPhone() {
        return noOfHighEndPhone;
    }

    public void setNoOfHighEndPhone(int noOfHighEndPhone) {
        this.noOfHighEndPhone = noOfHighEndPhone;
    }

    public int getNoOfMidRangePhone() {
        return noOfMidRangePhone;
    }

    public void setNoOfMidRangePhone(int noOfMidRangePhone) {
        this.noOfMidRangePhone = noOfMidRangePhone;
    }

    public int getNoOfLaptop() {
        return noOfLaptop;
    }

    public void setNoOfLaptop(int noOfLaptop) {
        this.noOfLaptop = noOfLaptop;
    }
}
