import Locators.Locators;
import Utils.ExcelHandling;
import org.example.FundTransferPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


import java.util.List;
import java.util.Map;


public class FundTransferTest extends BaseTest {
    @Test
    public void FundTransfer() throws InterruptedException {

        String fileName = System.getProperty("user.dir") + "/File/beneficiary_data_1.xlsx";
        List<Map<String, String>> loginRows = ExcelHandling.readSheet(fileName,"login");
        List<Map<String, String>> ownBankRows = ExcelHandling.readSheet(fileName, "Own bank");
        List<Map<String, String>> otherBankBeneficiaryRows = ExcelHandling.readSheet(fileName, "Other Bank Account");
        List<Map<String, String>> bKashRows = ExcelHandling.readSheet(fileName,"Bkash");
        List<Map<String, String>> ownAccountTransferRows = ExcelHandling.readSheet(fileName,"ownAccountTransfer");
        List<Map<String, String>> ownBankAccountTransferRows = ExcelHandling.readSheet(fileName,"ownBankTransfer");
        List<Map<String, String>> otherBankRows = ExcelHandling.readSheet(fileName,"otherBankTransfer");
        List<Map<String, String>> bkashTransferRows = ExcelHandling.readSheet(fileName,"bkashTransfer");

        FundTransferPage ft = new FundTransferPage(driver);

        for(Map<String, String> row1: loginRows) {
            ft.performLogin(row1.get("UserName"), row1.get("Password"));
        }
        ft.clickSubmit();
        ft.FundTransfer();

        ft.FundTransferBeneficiary();

//        for (Map<String, String> row : ownBankRows) {
//            ft.addBeneficiaryOwnBank(row.get("AccountNumber"));
//            ft.handleSuccessMessage();
//        }
        for (Map<String, String> row : ownBankRows) {

            ft.addBeneficiaryOwnBank(row.get("AccountNumber"));
            String actualMessage = ft.getBeneficiarySuccessMessage();
            String expectedMessage = "Beneficiary Added Successfully!";
            Assert.assertEquals(actualMessage, expectedMessage, "Beneficiary creation failed!");
            ft.handleSuccessMessage();
        }



        for (Map<String, String> data_1 : ownBankAccountTransferRows) {
            ft.ownBankTransfer(data_1.get("From Account Number"), data_1.get("Account Type"), data_1.get("To Account Number"), data_1.get("Amount"),data_1.get("Description"));
            String actualMessage = ft.getSuccessMessageOwnBankTransfer();
            String expectedMessage = "Own bank account fund transfer completed successfully!";
            Assert.assertEquals(actualMessage,expectedMessage,"Transaction Failed");
            ft.handleSuccessMessageOwnBankTransfer();

        }
        for (Map<String, String> data_2 : otherBankBeneficiaryRows) {
            ft.addBeneficiaryOtherBank("Other Bank", data_2.get("AccountNumber"), data_2.get("AccountName"), data_2.get("OtherBankName"), data_2.get("District"), data_2.get("Branch"));

            String actualMessage = ft.getBeneficiarySuccessMessageOtherBank();
            String expectedMessage = "Beneficiary Added Successfully!";
            Assert.assertEquals(actualMessage, expectedMessage, "Beneficiary creation failed!");
            ft.handleSuccessMessageOtherBank();
        }
        for (Map<String, String> data_3 : otherBankRows ){
            ft.otherBankAccountTransfer(data_3.get("From Account Number"),data_3.get("Account Type"),data_3.get("To Account Number"),data_3.get("Amount"),data_3.get("Description"));
            String actualMessage = ft.getSuccessMessageOtherBank();
            String expectedMessage = "Other bank fund transfer request received successfully.";
            Assert.assertEquals(actualMessage,expectedMessage,"Transaction Failed");
            ft.handleSuccessMessageOtherBankTransfer();

        }
        for (Map<String, String> data_4 : ownAccountTransferRows) {
            ft.ownAccountTransfer(data_4.get("From Account Number"), data_4.get("Account Type"), data_4.get("To Account Number"),data_4.get("Amount"),data_4.get("Description"));
            String actualMessage = ft.getSuccessMessageOtherBank();
            String expectedMessage = "Own account fund transfer completed successfully!";
            Assert.assertEquals(actualMessage,expectedMessage,"Transaction Failed");
            ft.handleSuccessMessageOtherBankTransfer();

        }
//        for (Map<String, String> data_5 : bkashTransferRows){
//            ft.bkashTransfer(data_5.get("From Account Number"),data_5.get("To Account Number"), data_5.get("Amount"), data_5.get("Description"));
//        }
//
//        for (Map<String, String> data_1 : bKashRows) {
//            ft.addBeneficiaryBkash("BKash", data_1.get("Account number"), data_1.get("Account Description"));
//        }


//        ft.ownAccountTransfer("0421130003733 - DEPOSIT", "Transfer to own a/c", "0514120000712", "100", "Test");
//        ft.ownBankTransfer("0421130003733 - DEPOSIT", "Transfer within AIB PLC a/c", "1941410000067 - XYZ", "100", "test");
//        ft.otherBankAccountTransfer("0421130003733 - DEPOSIT", "Transfer to other bank", "20501310100537209 - xyz", "100", "test");
//        ft.bkashTransfer("0421130003733 - DEPOSIT", "01971121600 - MOHAMMAD ABDUL HAIYE", "100", "test");
//        ft.cardStatement("5402441990999996", "06-2021");


    }
}