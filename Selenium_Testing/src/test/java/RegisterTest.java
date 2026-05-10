import org.example.RegistrationPage;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class RegisterTest extends BaseTest{
    @Test
    public void Register () throws InterruptedException {
        String fileName = System.getProperty("user.dir") + "/File/beneficiary_data_1.xlsxx";
        List<Map<String,String>> registerRows = Utils.ExcelHandling.readSheet(fileName,"Register");

        RegistrationPage register = new RegistrationPage(driver);
        register.clickRetailButton();

        for(Map<String, String> data : registerRows){
            register.accountRegistration(data.get("AccountNumber"),data.get("UserName"), data.get("Email"), data.get("MobileNumber"),data.get("DocumentType"), data.get("NID"));

        }
    }

}
