package org.example;

import Locators.Locators;
import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.WebDriver;

public class FundTransferPage extends BasePage {

    public FundTransferPage(WebDriver driver) {
        super(driver);
        Locators locators = new Locators();
    }

    public void performLogin(String username, String password) throws InterruptedException {
        inputData(Locators.userName, username);
        inputData(Locators.password, password);
        Thread.sleep(8000);


    }

    public void clickSubmit() throws InterruptedException {
        clickElement(Locators.loginButton);
        Thread.sleep(3000);
    }

    public void FundTransfer() throws InterruptedException {
        clickElement(Locators.fundTransferButton);
        Thread.sleep(7000);
    }
    public void FundTransferBeneficiary() throws InterruptedException {
        clickElement(Locators.fundTransferBeneficiaryButton);
        Thread.sleep(4000);

    }

//    public void addBeneficiaryOwnBank(String data) throws InterruptedException {
//
//        inputData(Locators.addBeneficiaryAccount, data);
//        clickElement(Locators.checkButtton);
//        Thread.sleep(2000);
//        clickElement(Locators.saveButtonOwnBank);
//        Thread.sleep(7000);
//        clickByMouse(Locators.beneficiaryMessage);
//        Thread.sleep(3000);
//        clickElement(Locators.beneficiarySuccessMessage);
//        Thread.sleep(9000);
//        clickElement(Locators.addBeneficiary_1);
//        Thread.sleep(4000);
//    }


    public void addBeneficiaryOwnBank(String data) throws InterruptedException {
        clickElement(Locators.addBeneficiary);
        Thread.sleep(5000);
        inputData(Locators.addBeneficiaryAccount, data);
        clickElement(Locators.checkButtton);
        Thread.sleep(3000);

        clickElement(Locators.saveButtonOwnBank);
        Thread.sleep(6000);
    }

    public String getBeneficiarySuccessMessage() throws InterruptedException {
//        clickByMouse(Locators.successMessage);
//        Thread.sleep(5000);

        String message = getElement(Locators.successMessage).getText();
        Thread.sleep(5000);

        return message;
    }
    public void handleSuccessMessage() throws InterruptedException {
        clickByMouse(Locators.beneficiaryMessage);

        Thread.sleep(3000);

        clickElement(Locators.beneficiarySuccessMessage);
        Thread.sleep(3000);
    }

//        clickElement(Locators.addBeneficiary_1);
//        Thread.sleep(3000);

    public void addBeneficiaryOtherBank(String TransferTo, String AccountNumber, String AccountName, String BankName,String district, String branch) throws InterruptedException {

        clickElement(Locators.addBeneficiary_1);
        Thread.sleep(5000);
        clickElement(Locators.addBeneficiary);
        Thread.sleep(5000);
        clickElement(Locators.transferTo);
        inputData(Locators.transferToInput, TransferTo);
        pressEnter(Locators.transferToInput);
        Thread.sleep(3000);
        inputData(Locators.beneficiaryAccountNumber, AccountNumber);
        Thread.sleep(3000);
        inputData(Locators.beneficiaryAccountName, AccountName);
        Thread.sleep(3000);
        clickElement(Locators.clickBank);
        Thread.sleep(2000);
        inputData(Locators.BankInput, BankName);
        Thread.sleep(3000);
        pressEnter(Locators.BankInput);
        Thread.sleep(2000);
        clickElement(Locators.clickDistrict);
        Thread.sleep(2000);
        inputData(Locators.districtInput, district);
        Thread.sleep(3000);
        pressEnter(Locators.districtInput);
        Thread.sleep(2000);
        clickElement(Locators.clickBranch);
        Thread.sleep(2000);
        inputData(Locators.InputBranch, branch);
        Thread.sleep(3000);
        pressEnter(Locators.InputBranch);
        Thread.sleep(2000);
        clickElement(Locators.SaveButtonOtherBank);
        Thread.sleep(7000);
    }
    public String getBeneficiarySuccessMessageOtherBank() throws InterruptedException {
        String message = getElement(Locators.successMessage).getText();
        Thread.sleep(5000);
        return message;

    }
    public void handleSuccessMessageOtherBank() throws InterruptedException {

        clickByMouse(Locators.beneficiaryMessage);
        Thread.sleep(3000);
        clickElement(Locators.beneficiarySuccessMessage);
        Thread.sleep(7000);


    }
    public void addBeneficiaryBkash(String TransferTo1,String BkashNumber, String BkashDescription) throws InterruptedException {

        clickElement(Locators.transferTo);
        inputData(Locators.transferToInput,TransferTo1);
        pressEnter(Locators.transferToInput);
        Thread.sleep(2000);
        inputData(Locators.bKashAccountNumber,BkashNumber);
        Thread.sleep(2000);
        inputData(Locators.bKashDescription,BkashDescription);
        Thread.sleep(3000);
//        clickElement(Locators.saveButtonBkash);
//        Thread.sleep(2000);
        clickElement(Locators.cancelButtonBkash);
        Thread.sleep(5000);

    }
    public void ownAccountTransfer(String FromAccountNumber, String AccountTypeOwnAccount,String BeneficiaryAccountNumber, String Amount, String Particulars) throws InterruptedException {
        clickElement(Locators.bankAccountTransferButton);
        Thread.sleep(4000);
        clickElement(Locators.fromAccountOwnAccount);
        Thread.sleep(2000);
        selectByVisibleText(Locators.fromAccountOwnAccount, FromAccountNumber);
        Thread.sleep(2000);
        clickByMouse(Locators.fromAccountOwnAccount);
        Thread.sleep(3000);
        clickElement(Locators.accountTypeOwnAccountClick);
        Thread.sleep(1000);
        inputData(Locators.accountTypeOwnAccountInput, AccountTypeOwnAccount);
        Thread.sleep(2000);
        pressEnter(Locators.accountTypeOwnAccountInput);
        Thread.sleep(2000);
        clickElement(Locators.beneficiaryTypeOwnAccount);
        Thread.sleep(2000);
        inputData(Locators.beneficiaryTypeOwnAccountInput,BeneficiaryAccountNumber);
        Thread.sleep(2000);
        pressEnter(Locators.beneficiaryTypeOwnAccountInput);
        Thread.sleep(2000);
        inputData(Locators.TransactionAmountOwnAccount, Amount);
        Thread.sleep(2000);
        inputData(Locators.TransactionParticularsOwnAccount, Particulars);
        Thread.sleep(2000);
        clickElement(Locators.TransferFundButtonOwnAccount);
        Thread.sleep(2000);
        clickElement(Locators.ConfirmButtonOwnAccount);
        Thread.sleep(5000);


    }

    public void ownBankTransfer(String FromAccountNumber,String AccountTypeOwnAccount,String ToAccountNumber,String Amount,String Particulars) throws InterruptedException {
        clickElement(Locators.bankAccountTransferButton);
        Thread.sleep(4000);
        clickElement(Locators.FromAccountOwnBank);
        Thread.sleep(3000);
        selectByVisibleText(Locators.FromAccountOwnBank, FromAccountNumber);
        Thread.sleep(4000);
        clickByMouse(Locators.FromAccountOwnBank);
        Thread.sleep(3000);
        clickElement(Locators.accountTypeOwnBankClick);
        Thread.sleep(1000);
        inputData(Locators.accountTypeOwnBankInput, AccountTypeOwnAccount);
        Thread.sleep(2000);
        pressEnter(Locators.accountTypeOwnBankInput);
        Thread.sleep(2000);
        clickElement(Locators.beneficiaryTypeOwnBank);
        Thread.sleep(2000);
        inputData(Locators.beneficiaryTypeOwnBankInput, ToAccountNumber);
        Thread.sleep(4000);
        pressEnter(Locators.beneficiaryTypeOwnBankInput);
        Thread.sleep(5000);
        inputData(Locators.TransactionAmountOwnBank, Amount);
        Thread.sleep(2000);
        inputData(Locators.TransactionParticularsOwnBank, Particulars);
        Thread.sleep(2000);
        clickElement(Locators.TransferFundButtonOwnBank);
        Thread.sleep(2000);
        clickElement(Locators.ConfirmButtonOwnBank);
        Thread.sleep(5000);
    }
    public String getSuccessMessageOwnBankTransfer() throws InterruptedException {
        String message = getElement(Locators.SuccessMessageOwnBankTransfer).getText();
        Thread.sleep(3000);
        return message;

    }
    public void handleSuccessMessageOwnBankTransfer() throws InterruptedException {
        clickByMouse(Locators.beneficiaryMessage);
        Thread.sleep(3000);
        clickElement(Locators.beneficiarySuccessMessage);
        Thread.sleep(7000);

    }

    public void otherBankAccountTransfer( String OtherBank,String AccountType,String BeneficiaryAccount,String Amount, String Particulars ) throws InterruptedException {
        clickElement(Locators.bankAccountTransferButton);
        Thread.sleep(2000);
        clickElement(Locators.fromAccountOtherBank);
        Thread.sleep(4000);
        selectByVisibleText(Locators.fromAccountOtherBank, OtherBank);
        Thread.sleep(2000);
        clickByMouse(Locators.fromAccountOtherBank);
        Thread.sleep(2000);
        clickElement(Locators.accountTypeOtherBank);
        Thread.sleep(2000);
        inputData(Locators.accountTypeOtherBankInput, AccountType);
        Thread.sleep(2000);
        pressEnter(Locators.accountTypeOtherBankInput);
        Thread.sleep(4000);
        clickElement(Locators.beneficiaryAccountOtherBank);
        Thread.sleep(2000);
        inputData(Locators.beneficiaryAccountOtherBankInput, BeneficiaryAccount);
        Thread.sleep(2000);
        pressEnter(Locators.beneficiaryAccountOtherBankInput);
        Thread.sleep(4000);
        inputData(Locators.amountOtherBank, Amount);
        Thread.sleep(2000);
        inputData(Locators.ParticularsOtherBank, Particulars);
        Thread.sleep(2000);
        clickElement(Locators.submitButtonOtherBank);
        Thread.sleep(2000);
        clickElement(Locators.confirmButtonOtherBank);
        Thread.sleep(5000);

    }
    public String getSuccessMessageOtherBank() throws InterruptedException {
        String message = getElement(Locators.SuccessMessageOwnBankTransfer).getText();
        Thread.sleep(3000);
        return message;
    }
    public void handleSuccessMessageOtherBankTransfer() throws InterruptedException {
        clickByMouse(Locators.beneficiaryMessage);
        Thread.sleep(3000);
        clickElement(Locators.beneficiarySuccessMessage);
        Thread.sleep(7000);

    }

    public void bkashTransfer(String FromAccount,String BeneficiaryAccount, String Amount,String Particular) throws InterruptedException {
        clickElement(Locators.MFS_Transfer);
        Thread.sleep(2000);
        clickElement(Locators.bkashButton);
        Thread.sleep(3000);
        clickElement(Locators.fromAccountBkash);
        Thread.sleep(2000);
        selectByVisibleText(Locators.fromAccountBkash,FromAccount);
        Thread.sleep(2000);
        clickByMouse(Locators.fromAccountBkash);
        Thread.sleep(2000);
        clickElement(Locators.beneficiaryAccountBkash);
        Thread.sleep(2000);
        inputData(Locators.beneficiaryAccountBkashInput,BeneficiaryAccount);
        Thread.sleep(2000);
        pressEnter(Locators.beneficiaryAccountBkashInput);
        Thread.sleep(2000);
        inputData(Locators.amountBkash,Amount);
        Thread.sleep(2000);
        inputData(Locators.ParticularsBkash,Particular);
        Thread.sleep(2000);
        clickElement(Locators.submitButtonBkash);
        Thread.sleep(2000);
        clickElement(Locators.confirmButtonBkash);
        Thread.sleep(2000);

    }

//    public void cardStatement(String cardNumber, String Date) throws InterruptedException {
//        clickElement(Locators.cardStatementButton);
//        Thread.sleep(2000);
//        clickElement(Locators.cardStatementButton1);
//        Thread.sleep(2000);
//        inputData(Locators.cardNumber,cardNumber);
//        Thread.sleep(2000);
//        inputData(Locators.Date, Date);
//        Thread.sleep(2000);
//        pressEnter(Locators.Date);
//        Thread.sleep(2000);
//        clickElement(Locators.viewStatementButtonBill);
//        Thread.sleep(5000);
//        scrollToBottom();
//        clickElement(Locators.cardUnbilledStatement);
//        Thread.sleep(2000);
//        inputData(Locators.cardNumberUnbill,cardNumber);
//        Thread.sleep(2000);
//        clickElement(Locators.viewStatementButtonUnbill);
//        Thread.sleep(2000);
//    }
//
//





}
