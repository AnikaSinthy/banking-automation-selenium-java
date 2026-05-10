package Locators;

import org.openqa.selenium.By;
//import org.openqa.selenium.devtools.v136.fedcm.model.Account;

public class Locators {
    public static final By userName = By.xpath("//input[@name='Credentials.UserName']");
    public static final By password = By.xpath("//input[@id='primary_secu']");
    public static final By loginButton = By.xpath("//input[@type=\"submit\"]");
    public static final By accountInformation = By.xpath("//i[@class=\"fa fa-info-circle\"]");
    public static final By accountList = By.xpath("//a[@href=\"/aibl/dev/client/Account/Index\"]");
    public static final By detail = By.xpath("//a[@class=\"btn btn-xs btn-info\"]");
    public static final By closeButton = By.xpath("//button[@class=\"btn btn-info\"]");
    public static final By statement = By.xpath("//a[@title=\"Click for statement\"]");
    public static final By search = By.xpath("//input[@type=\"search\"]");
    public static final By Statement = By.xpath("//a[@title=\"Click for statement\"]");
    public static final By statementButton = By.id("submitbtn");
    public static final By accountNumber = By.xpath("//select[@id=\"ddlAccNumbers\"]");



    public static final By accountOpening = By.xpath("//a[@href=\"/dev/client/Account/Create\"]");
    public static final By accountType = By.xpath("//span[@class=\"select2-selection__arrow\"]");
    public static final By accountTypeInput = By.xpath("(//input[@class=\"select2-search__field\"])[1]");
    public static final By tenure = By.xpath("//span[@class=\"select2-selection__placeholder\"]");
    public static final By tenureSize = By.cssSelector("input.select2-search__field");
    public static final By linkAccount = By.id("select2-ddlAccNumbers-container");
    public static final By linkAccountInput = By.xpath("//input[@role=\"textbox\"]");
    public static final By amount = By.xpath("//select[@id=\"ddlSspAmount\"]");
    public static final By selectAmount = By.id("ddlSspAmount");
    public static final By amountInput = By.xpath("//input[@id=\"hfsspamount\"]");
    public static final By autoDebit = By.xpath("//*[@id=\"sspSpecificControlls\"]/div/div[2]/div");
    public static final By condition = By.xpath("//*[@id=\"tc_div\"]/div[2]/label/div");
    public static final By submitButton = By.id("submitbtn");
    public static final By confirmButton = By.id("submitbtn");

    //Fund Transfer Beneficiary
    public static final By fundTransferButton =By.xpath("//i[@class=\"fa fa-exchange\"]");
    public static final By fundTransferBeneficiaryButton =By.xpath("//a[@href=\"/dev/client/FundTransfer/PayeeAccount\"]");
    public static final By addBeneficiary = By.xpath("//input[@id=\"btnCreateFTAcc\"]");
    public static final By addBeneficiaryAccount = By.xpath("//input[@id='txt_acc_number']");
    public static final By checkButtton = By.xpath("//button[@id=\"btn-checkAcc\"]");
    public static final By saveButtonOwnBank = By.id("btn-addAcc");
    public static final By beneficiaryMessage = By.xpath("//h4[@class=\"ui-pnotify-title\"]");
    public static final By beneficiarySuccessMessage = By.xpath("//span[@class=\"glyphicon glyphicon-remove\"]");
    public static final By successMessage = By.xpath("//div[@class=\"ui-pnotify-text\"]");
    //Add other bank beneficiary
    public static final By addBeneficiary_1 = By.xpath("//a[@class=\"btn btn-success btn-sm\"]");
    public static final By transferTo = By.xpath("//span[@class=\"select2-selection__arrow\"]");
    public static final By transferToInput = By.xpath("(//input[@class=\"select2-search__field\"])[1]");
    public static final By beneficiaryAccountNumber = By.id("txt_acc_number");
    public static final By beneficiaryAccountName = By.xpath("//input[@id=\"txt_acc_name\"]");
    public static final By clickBank = By.xpath("//span[@id=\"select2-ddlAllBanks-container\"]");
    public static final By BankInput = By.xpath("(//input[@class=\"select2-search__field\"])[1]");
    public static final By clickDistrict = By.xpath("//span[@id = \"select2-ddlAllDistricts-container\"]");
    public static final By districtInput = By.cssSelector("input.select2-search__field");
    public static final By clickBranch = By.id("select2-ddlBranches-container");
    public static final By InputBranch = By.xpath("//input[@role=\"textbox\"]");
    public static final By SaveButtonOtherBank = By.id("btn-addAcc");
    public static final By bKashAccountNumber = By.name("PayeeAccNumber");
    public static final By bKashDescription = By.name("AccountDescription");
    public static final By saveButtonBkash = By.id("btn-addAcc");
    public static final By cancelButtonBkash = By.cssSelector("button.btn-warning");

    //OWN Account Transfer
    public static final By bankAccountTransferButton= By.xpath("//a[@href=\"/dev/client/FundTransfer/Transfer\"]");
    public static final By fromAccountOwnAccount = By.cssSelector("select.form-control");
    public static final By accountTypeOwnAccountClick = By.id("select2-PaidAccType-container");
    public static final By accountTypeOwnAccountInput = By.cssSelector("input.select2-search__field");
    public static final By beneficiaryTypeOwnAccount = By.id("select2-ddlPayeeAccounts-container");
    public static final By beneficiaryTypeOwnAccountInput = By.cssSelector("input.select2-search__field");
    public static final By TransactionAmountOwnAccount = By.id("txtAmount");
    public static final By TransactionParticularsOwnAccount = By.id("Particulars");
    public static final By TransferFundButtonOwnAccount = By.id("submitbtn");
    public static final By ConfirmButtonOwnAccount = By.id("submitbtn");

    //Own Bank Account Transfer
    public static final By FromAccountOwnBank = By.xpath("//select[@id='ddlAccNumbers']");
    public static final By accountTypeOwnBankClick = By.id("select2-PaidAccType-container");
    public static final By accountTypeOwnBankInput = By.cssSelector("input.select2-search__field");
    public static final By beneficiaryTypeOwnBank= By.id("select2-ddlPayeeAccounts-container");
    public static final By beneficiaryTypeOwnBankInput = By.xpath("//input[@class='select2-search__field']");
    public static final By TransactionAmountOwnBank = By.xpath("//input[@id=\"txtAmount\"]");
    public static final By TransactionParticularsOwnBank= By.id("Particulars");
    public static final By TransferFundButtonOwnBank = By.id("submitbtn");
    public static final By ConfirmButtonOwnBank = By.xpath("//button[@value=\"submit\"]");
    public static final By SuccessMessageOwnBankTransfer = By.xpath("//div[@class=\"ui-pnotify-text\"]");

    //Other Bank Account Transfer
    public static final By fromAccountOtherBank = By.cssSelector("select.form-control");;
    public static final By accountTypeOtherBank = By.cssSelector("span.select2-selection__rendered");
    public static final By accountTypeOtherBankInput = By.xpath("//input[@class=\"select2-search__field\"]");
    public static final By beneficiaryAccountOtherBank = By.cssSelector("span.select2-selection__placeholder");
    public static final By beneficiaryAccountOtherBankInput = By.cssSelector("input.select2-search__field");
    public static final By amountOtherBank = By.xpath("//input[@name=\"Amount\"]");
    public static final By ParticularsOtherBank = By.xpath("//input[@name=\"Particulars\"]");
    public static final By submitButtonOtherBank = By.xpath("//button[@type=\"submit\"]");
    public static final By confirmButtonOtherBank = By.xpath("//button[@id=\"submitbtn\"]");

    //Bkash Transfer
    public static final By MFS_Transfer = By.xpath("//a[contains(text(),'MFS Transfer')]\n");
    public static final By bkashButton = By.xpath("//a[@href=\"/dev/client/FundTransfer/MobileTransfer\"]");
    public static final By fromAccountBkash = By.cssSelector("select.form-control");
    public static final By beneficiaryAccountBkash = By.cssSelector("span.select2-selection__placeholder");
    public static final By beneficiaryAccountBkashInput = By.cssSelector("input.select2-search__field");
    public static final By amountBkash = By.xpath("//input[@name=\"Amount\"]");
    public static final By ParticularsBkash = By.xpath("//input[@name=\"Particulars\"]");
    public static final By submitButtonBkash = By.xpath("//button[@type=\"submit\"]");
    public static final By confirmButtonBkash = By.xpath("//button[@id=\"submitbtn\"]");


    //Card Statement
    public static final By cardStatementButton = By.xpath("//i[@class=\"fa fa-credit-card-alt\"]");
    public static final By cardStatementButton1 = By.xpath("//a[@href=\"/dev/client/CardInfo/InitiateStatement\"]");
    public static final By cardNumber = By.xpath("//input[@class=\"form-control\"]");
    public static final By Date = By.xpath("//input[@id=\"txt_stmt_date\"]");
    public static final By viewStatementButtonBill = By.xpath("//button[@id=\"submitbtn\"]");
    public static final By cardUnbilledStatement = By.xpath("//a[@href=\"/dev/client/CardInfo/InitiateUnbilledStatement\"]");
    public static final By cardNumberUnbill = By.xpath("//input[@class=\"form-control\"]");
    public static final By viewStatementButtonUnbill = By.xpath("//button[@id=\"submitbtn\"]");







        //Mobile Recharge
    public static final By Mobile_Recharge = By.xpath("//i[@class=\"fa fa-mobile\"]");
    public static final By recharge_account_management = By.xpath("//a[@href=\"/aibl/dev/client/TopUp/TopupAccount\"]");
    public static final By recharge_beneficiary = By.xpath("//input[@class=\"btn btn-success btn-sm\"]");
    public static final By accountNumberRecharge = By.xpath("//input[@id=\"txt_acc_name\"]");
    public static final By mobileNumberInput = By.xpath("");



    //Registration
    public static final By retailButton = By.xpath("//a[@href=\"/aibl/dev/client/InternetRegistration/Register\"]");
    public static final By AccountNumber = By.xpath("//input[@id=\"accountNo\"]");
    public static final By UserName = By.xpath("//input[@id=\"txtUserName\"]");
    public static final By email = By.xpath("//input[@id=\"txtEmail\"]");
    public static final By mobileNumber = By.xpath("//input[@name=\"MobileNumber\"]");
    public static final By documentType = By.xpath("//select[@id=\"DocTypeName\"]");
    public static final By documentNumber = By.xpath("//input[@id=\"txtDocId\"]");
    public static final By conditionCheckBox = By.xpath("//ins[@class=\"iCheck-helper\"]");
    public static final By RegisterButton = By.xpath("//input[@value=\"Register\"]");



}
