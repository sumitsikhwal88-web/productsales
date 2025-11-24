package com.example.productsale.model;

public class ProfessionalClient {
    int clientId;
    String companyName;
    int businessRegistrationNumber;
    double annualRevenue;
    float costHighEndPhoneForHighRevenue = 1000;
    float costMidRangePhoneForHighRevenue = 550;
    float costLaptopForHighRevenue = 900;
    float costHighEndPhone = 1150;
    float costMidRangePhone = 600;
    float costLaptop = 1000;
    int noOfHighEndPhone;
    int noOfMidRangePhone;
    int noOfLaptop;

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public int getBusinessRegistrationNumber() {
        return businessRegistrationNumber;
    }

    public void setBusinessRegistrationNumber(int businessRegistrationNumber) {
        this.businessRegistrationNumber = businessRegistrationNumber;
    }

    public double getAnnualRevenue() {
        return annualRevenue;
    }

    public void setAnnualRevenue(float annualRevenue) {
        this.annualRevenue = annualRevenue;
    }

    public float getCostHighEndPhoneForHighRevenue() {
        return costHighEndPhoneForHighRevenue;
    }

    public void setCostHighEndPhoneForHighRevenue(float costHighEndPhoneForHighRevenue) {
        this.costHighEndPhoneForHighRevenue = costHighEndPhoneForHighRevenue;
    }

    public float getCostMidRangePhoneForHighRevenue() {
        return costMidRangePhoneForHighRevenue;
    }

    public void setCostMidRangePhoneForHighRevenue(float costMidRangePhoneForHighRevenue) {
        this.costMidRangePhoneForHighRevenue = costMidRangePhoneForHighRevenue;
    }

    public float getCostLaptopForHighRevenue() {
        return costLaptopForHighRevenue;
    }

    public void setCostLaptopForHighRevenue(float costLaptopForHighRevenue) {
        this.costLaptopForHighRevenue = costLaptopForHighRevenue;
    }

    public float getCostHighEndPhone() {
        return costHighEndPhone;
    }

    public void setCostHighEndPhone(float costHighEndPhone) {
        this.costHighEndPhone = costHighEndPhone;
    }

    public float getCostLaptop() {
        return costLaptop;
    }

    public void setCostLaptop(float costLaptop) {
        this.costLaptop = costLaptop;
    }

    public float getCostMidRangePhone() {
        return costMidRangePhone;
    }

    public void setCostMidRangePhone(float costMidRangePhone) {
        this.costMidRangePhone = costMidRangePhone;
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
