package com.example.productsale.service;

import com.example.productsale.model.IndividualClient;
import com.example.productsale.model.ProfessionalClient;
import com.example.productsale.model.ShoppingCart;
import org.springframework.stereotype.Service;


public class Calculate {

    public float calculateForIndividualClient(IndividualClient individualClient){
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.setNoOfHighEndPhone(individualClient.getNoOfHighEndPhone());
        shoppingCart.setNoOfLaptop(individualClient.getNoOfLaptop());
        shoppingCart.setNoOfMidRangePhone(individualClient.getNoOfMidRangePhone());
        shoppingCart.setShoppingCost(individualClient.getCostHighEndPhone()*shoppingCart.getNoOfHighEndPhone()
        +individualClient.getCostMidRangePhone()*shoppingCart.getNoOfMidRangePhone()
        +individualClient.getCostLaptop()*shoppingCart.getNoOfLaptop());
        return shoppingCart.getShoppingCost();
    }
    public float calculateForProfessionalClient(ProfessionalClient professionalClient) {
        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.setNoOfHighEndPhone(professionalClient.getNoOfHighEndPhone());
        shoppingCart.setNoOfLaptop(professionalClient.getNoOfLaptop());
        shoppingCart.setNoOfMidRangePhone(professionalClient.getNoOfMidRangePhone());
        if(professionalClient.getAnnualRevenue() < 10000000)
            shoppingCart.setShoppingCost(professionalClient.getCostHighEndPhone()*shoppingCart.getNoOfHighEndPhone()
                    +professionalClient.getCostMidRangePhone()*shoppingCart.getNoOfMidRangePhone()
                    +professionalClient.getCostLaptop()*shoppingCart.getNoOfLaptop());
        else
            shoppingCart.setShoppingCost(professionalClient.getCostHighEndPhoneForHighRevenue()*shoppingCart.getNoOfHighEndPhone()
                    +professionalClient.getCostMidRangePhoneForHighRevenue()*shoppingCart.getNoOfMidRangePhone()
                    +professionalClient.getCostLaptopForHighRevenue()*shoppingCart.getNoOfLaptop());
        return shoppingCart.getShoppingCost();
    }
}
