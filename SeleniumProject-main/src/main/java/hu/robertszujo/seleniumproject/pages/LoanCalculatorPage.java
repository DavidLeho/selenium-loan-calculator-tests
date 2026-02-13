package hu.robertszujo.seleniumproject.pages;

import com.aventstack.extentreports.ExtentTest;
import hu.robertszujo.seleniumproject.utils.ElementActions;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class LoanCalculatorPage extends BasePageObject {

    public LoanCalculatorPage(WebDriver driver, ExtentTest reporter) {
        super(driver, reporter);
    }

    // *** Elements ***

    @FindBy(css = "div[class='content_hitelmaximum']")
    private WebElement calculatorForm;
    @FindBy(id = "meletkor")
    private WebElement ageInput;
    @FindBy(id = "eletkor_error")
    private WebElement ageErrorMessage;
    @FindBy(id = "ingatlan_erteke")
    private WebElement propertyValueInput;
    @FindBy(id = "ingatlan_erteke_error")
    private WebElement propertyValueErrorMessage;
    @FindBy(id = "egyedul")
    private WebElement singleEarnerToggle;
    @FindBy(id = "tobben")
    private WebElement multiEarnerToggle;
    @FindBy(id = "mjovedelem")
    private WebElement householdIncomeInput;
    @FindBy(id = "mjovedelem_error")
    private WebElement householdIncomeError;
    @FindBy(css = "input.mennyit_kaphatok")
    private WebElement calculateButton;
    @FindBy(id = "meglevo_torleszto")
    private WebElement existingLoansMonthlyPaymentInput;
    @FindBy(id = "meglevo_torleszto_error")
    private WebElement existingLoansMonthlyPaymentError;
    @FindBy(id = "folyoszamla")
    private WebElement bankAccountBalanceInput;
    @FindBy(id = "box_1")
    private WebElement resultLoanBox;
    @FindBy(id = "box_1_max_desktop")
    private WebElement loanSumValue;
    @FindBy(id = "kedvezmeny_biztositasm")
    private WebElement paymentProtectionInsuranceCheckbox;
    @FindBy(id = "box_1_thm")
    private WebElement thmValue;
    @FindBy(id = "kedvezmeny_babavarom")
    private WebElement babavaroCheckbox;

    // *** Element methods ***

    public void waitForCalculatorFormToBeDisplayed() {
        reporter.info("Waiting for calculator form to be displayed");
        ElementActions.waitForElementToBeDisplayed(calculatorForm, driver);
    }

    public boolean isCalculatorFormDisplayedAfterWaiting() {
        try {
            waitForCalculatorFormToBeDisplayed();
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void setAge(int age) {
        waitForAgeInputToBeDisplayed();
        reporter.info("Set age: " + age);
        ageInput.clear();
        ageInput.sendKeys(String.valueOf(age));
        ageInput.sendKeys(Keys.TAB);
    }

    public void waitForAgeInputToBeDisplayed() {
        reporter.info("Waiting for age input to be displayed");
        ElementActions.waitForElementToBeDisplayed(ageInput, driver);
    }


    public boolean isAgeErrorMessageDisplayedAfterWaiting() {
        try {
            ElementActions.waitForElementToBeDisplayed(ageErrorMessage, driver);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isAgeErrorMessageNotDisplayedAfterWaiting() {
        try {
            return !ageErrorMessage.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void setPropertyValue(int value) {
        reporter.info("Set property value: " + value);

        ElementActions.waitForElementToBeDisplayed(propertyValueInput, driver);
        propertyValueInput.clear();
        propertyValueInput.sendKeys(String.valueOf(value));
        propertyValueInput.sendKeys(Keys.TAB);
    }

    public boolean isPropertyValueErrorDisplayedAfterWaiting() {
        try {
            ElementActions.waitForElementToBeDisplayed(propertyValueErrorMessage, driver);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isPropertyValueErrorNotDisplayed() {
        try {
            return !propertyValueErrorMessage.isDisplayed();
        } catch (NoSuchElementException e) {
            return true;
        }
    }

    public void setSingleEarnerHouseholdIncome(int income) {
        reporter.info("Set single earner household income: " + income);
        householdIncomeInput.clear();
        householdIncomeInput.sendKeys(String.valueOf(income));
        householdIncomeInput.sendKeys(Keys.TAB);
    }

    public boolean isHouseholdIncomeErrorDisplayedAfterWaiting() {
        try {
            ElementActions.waitForElementToBeDisplayed(householdIncomeError, driver);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isHouseholdIncomeErrorNotDisplayedAfterWaiting() {
        try {
            return !householdIncomeError.isDisplayed();
        } catch (NoSuchElementException e) {
            return true;
        }
    }

    public void setMultiEarnerHouseholdIncome(int income) {
        reporter.info("Set multi earner household income: " + income);
        multiEarnerToggle.click(); // id = tobben
        householdIncomeInput.click();
        householdIncomeInput.clear();
        householdIncomeInput.sendKeys(String.valueOf(income));
        householdIncomeInput.sendKeys(Keys.TAB);
    }


    public void clickCalculate() {
        reporter.info("Clicking calculate button");
        new Actions(driver)
                .moveToElement(existingLoansMonthlyPaymentInput)
                .doubleClick()
                .perform();
        calculateButton.click();
    }

    public void setExistingLoansMonthlyPayment(int amount) {
        reporter.info("Set existing loans monthly payment: " + amount);
        ElementActions.waitForElementToBeDisplayed(existingLoansMonthlyPaymentInput, driver);
        existingLoansMonthlyPaymentInput.clear();
        existingLoansMonthlyPaymentInput.sendKeys(String.valueOf(amount));
        existingLoansMonthlyPaymentInput.sendKeys(Keys.TAB);
    }

    public boolean isExistingLoansMonthlyPaymentErrorDisplayedAfterWaiting() {
        try {
            ElementActions.waitForElementToBeDisplayed(existingLoansMonthlyPaymentError, driver);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isExistingLoansMonthlyPaymentErrorNotDisplayedAfterWaiting() {
        try {
            return !existingLoansMonthlyPaymentError.isDisplayed();
        } catch (NoSuchElementException e) {
            return true;
        }
    }

    public void setBankAccountBalanceInput(int amount) {
        bankAccountBalanceInput.click();
        bankAccountBalanceInput.clear();
        bankAccountBalanceInput.sendKeys(String.valueOf(amount));
        bankAccountBalanceInput.sendKeys(Keys.TAB);
    }

    public boolean isLoanResultsDisplayedAfterWaiting() {
        try {
            ElementActions.waitForElementToBeDisplayed(resultLoanBox, driver);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }


    public int getCalculatedLoanAmount() {
        reporter.info("Reading calculated loan amount");
        ElementActions.waitForElementToBeDisplayed(loanSumValue, driver);

        String rawText = loanSumValue.getText();

        String numeric = rawText
                .replace("Ft", "")
                .replace(" ", "")
                .trim();

        return Integer.parseInt(numeric);
    }

    public void waitForCalculationResult() {
        reporter.info("Waiting for calculation result");
        ElementActions.waitForElementToBeDisplayed(resultLoanBox, driver);
    }

    public void waitForCalculationResultToDisappearIfVisible() {
        try {
            ElementActions.waitForElementToDisappear(resultLoanBox, driver);
        } catch (TimeoutException e) {
            //
        }
    }

    public int recalculateAfterSettingPropertyValue(int propertyValue) {
        setPropertyValue(propertyValue);
        waitForCalculationResultToDisappearIfVisible();
        clickCalculate();
        waitForCalculationResult();
        return getCalculatedLoanAmount();
    }

    public int recalculateAfterSettingSingleEarnerIncome(int income) {
        setSingleEarnerHouseholdIncome(income);
        waitForCalculationResultToDisappearIfVisible();
        clickCalculate();
        waitForCalculationResult();
        return getCalculatedLoanAmount();
    }

    public int recalculateAfterSettingExistingLoansMonthlyPayment(int amount) {
        setExistingLoansMonthlyPayment(amount);
        waitForCalculationResultToDisappearIfVisible();
        clickCalculate();
        waitForCalculationResult();
        return getCalculatedLoanAmount();
    }

    public int recalculateAfterSettingCreditLimit(int amount) {
        setBankAccountBalanceInput(amount);
        waitForCalculationResultToDisappearIfVisible();
        clickCalculate();
        waitForCalculationResult();
        return getCalculatedLoanAmount();
    }

    public void setPaymentProtectionInsurance(boolean enabled) {
        reporter.info("Setting payment protection insurance to: " + enabled);
        ElementActions.waitForElementToBeDisplayed(paymentProtectionInsuranceCheckbox, driver);

        boolean isChecked = paymentProtectionInsuranceCheckbox.isSelected();
        if (isChecked != enabled) {
            paymentProtectionInsuranceCheckbox.click();
        }
    }

    public double getThm() {
        reporter.info("Reading THM value");
        ElementActions.waitForElementToBeDisplayed(thmValue, driver);

        String raw = thmValue.getText();
        String normalized = raw
                .replace("%", "")
                .replace(" ", "")
                .replace(",", ".")
                .trim();

        return Double.parseDouble(normalized);
    }

    public double recalculateAfterSettingPaymentProtectionInsurance(boolean enabled) {
        setPaymentProtectionInsurance(enabled);
        waitForCalculationResultToDisappearIfVisible();
        clickCalculate();
        waitForCalculationResult();
        return getThm();
    }

    public void setBabavaro(boolean enabled) {
        reporter.info("Setting Babavaro option to: " + enabled);
        ElementActions.waitForElementToBeDisplayed(babavaroCheckbox, driver);

        boolean isChecked = babavaroCheckbox.isSelected();
        if (isChecked != enabled) {
            babavaroCheckbox.click();
        }
    }

    public int recalculateAfterSettingBabavaro(boolean enabled) {
        setBabavaro(enabled);
        waitForCalculationResultToDisappearIfVisible();
        clickCalculate();
        waitForCalculationResult();
        return getCalculatedLoanAmount();
    }

}
