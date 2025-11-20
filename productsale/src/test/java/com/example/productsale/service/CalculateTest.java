package com.example.productsale.service;

//import org.junit.Test;
import com.example.productsale.model.IndividualClient;
import com.example.productsale.model.ProfessionalClient;
import org.junit.jupiter.api.extension.ExtendWith;
//import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)
public class CalculateTest {
    @InjectMocks
    private Calculate calculate;


    @Test
    public void testCalculateForIndividualClient() {
        IndividualClient ic = new IndividualClient();
        ic.setClientId(123);
        ic.setFirstName("Sam");
        ic.setLastName("Sharma");
        ic.setNoOfHighEndPhone(3);
        ic.setNoOfLaptop(2);
        assertEquals(calculate.calculateForIndividualClient(ic),6900);
    }

    @Test
    public void testCalculateForProfessionalClientHighRevenue(){
        ProfessionalClient pc = new ProfessionalClient();
        pc.setClientId(1234);
        pc.setCompanyName("CompanyXYZ");
        pc.setAnnualRevenue(20000000);
        pc.setNoOfHighEndPhone(3);
        pc.setNoOfLaptop(2);
        pc.setNoOfMidRangePhone(1);
        assertEquals(calculate.calculateForProfessionalClient(pc),5350);
    }

    @Test
    public void testCalculateForProfessionalClient(){
        ProfessionalClient pc = new ProfessionalClient();
        pc.setClientId(1234);
        pc.setCompanyName("CompanyXYZ");
        pc.setAnnualRevenue(9000000);
        pc.setNoOfHighEndPhone(3);
        pc.setNoOfLaptop(2);
        pc.setNoOfMidRangePhone(1);
        assertEquals(calculate.calculateForProfessionalClient(pc),6050);
    }
}
