package hu.robertszujo.seleniumproject;

import com.aventstack.extentreports.ExtentTest;
import hu.robertszujo.seleniumproject.constants.TestConstants;
import hu.robertszujo.seleniumproject.constants.TestContextConstants;
import hu.robertszujo.seleniumproject.pages.LoanCalculatorPage;
import hu.robertszujo.seleniumproject.pages.components.CookiePopup;
import org.assertj.core.api.Assertions;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class LoanCalculatorTests extends BaseTestClass {

    private ExtentTest reporter;

    // Page objects
    private LoanCalculatorPage loanCalculatorPage;
    private CookiePopup cookiePopup;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(ITestContext context, ITestResult result) {
        reporter = SuiteWideStorage.testReport.createTest(result.getMethod().getMethodName(), result.getMethod().getDescription());
        context.setAttribute(TestContextConstants.REPORTER, reporter);
        initializePageObjects();
    }

    public void initializePageObjects() {
        loanCalculatorPage = new LoanCalculatorPage(driver, reporter);
        cookiePopup = new CookiePopup(driver, reporter);
    }

    // *** Tests ***

    @Test(description = "Cookie popup should be displayed after page load")
    public void loadCalculatorPage_cookiePopupShouldBeDisplayed() {
        // Given + When
        driver.get(TestConstants.CALCULATOR_PAGE_URL);

        // Then
        Assertions.assertThat(cookiePopup.isCookiePopupDisplayedAfterWaiting())
                .as("Cookie popup should have displayed after page load")
                .isTrue();
        reporter.pass("Cookie popup was displayed successfully");
    }

    @Test(description = "Cookie popup should disappear after accepting cookies")
    public void acceptCookies_CookiePopupShouldDisappear() {
        //Given
        driver.get(TestConstants.CALCULATOR_PAGE_URL);
        cookiePopup.waitForCookiePopupToBeDisplayed();

        //When
        cookiePopup.clickOnCookieAcceptButton();

        //Then
        Assertions.assertThat(cookiePopup.hasCookiePopupDisappearedAfterWaiting())
                .as("Cookie popup should have disappeared")
                .isTrue();
        reporter.pass("Cookie popup has disappeared successfully");
    }
    
    @Test(description = "Calculator form should be displayed after page load & accepting cookies")
    public void loadPageAndAcceptCookies_CalculatorFormShouldBeDisplayed() {
        //Given + When
        loadPageAndAcceptCookies();
        
        //Then
        loanCalculatorPage.isCalculatorFormDisplayedAfterWaiting();
        reporter.pass("Loan calculator page was displayed successfully");
    }
    @Test(description = "Under 18 years old should not get loan calculation")
    public void under18YearsOld_shouldNotGetCalculation() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setAge(17);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isAgeErrorMessageDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "18 years old should not show age error")
    public void age18_shouldNotShowAgeError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setAge(18);

        // Then
        Assertions.assertThat(loanCalculatorPage.isAgeErrorMessageNotDisplayedAfterWaiting())
                .isTrue();
    }

    @Test(description = "65 years old should not show age error")
    public void age65_shouldNotShowAgeError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setAge(65);

        // Then
        Assertions.assertThat(loanCalculatorPage.isAgeErrorMessageNotDisplayedAfterWaiting())
                .isTrue();
    }

    @Test(description = "66 years old should show age validation error")
    public void age66_shouldShowAgeError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setAge(66);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isAgeErrorMessageDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Property value too low should show error")
    public void propertyValue_tooLow_shouldShowError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setPropertyValue(4999999);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isPropertyValueErrorDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Property value exactly 5000000 Ft should not show error")
    public void propertyValue_5M_shouldNotShowError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setPropertyValue(5000000);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isPropertyValueErrorNotDisplayed()
        ).isTrue();
    }

    @Test(description = "Single earner household should show error under 193000 Ft income")
    public void singleEarner_under193k_shouldShowError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setSingleEarnerHouseholdIncome(192999);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isHouseholdIncomeErrorDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Single earner household should not show error for 193000 Ft income")
    public void singleEarner_income193k_shouldNotShowError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setSingleEarnerHouseholdIncome(193000);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isHouseholdIncomeErrorNotDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Multi earner household should show error under 290000 Ft income")
    public void multiEarner_under290k_shouldShowError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setMultiEarnerHouseholdIncome(289999);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isHouseholdIncomeErrorDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Multi earner household should not show error for 290000 Ft income")
    public void multiEarner_income290k_shouldNotShowError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setMultiEarnerHouseholdIncome(290000);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isHouseholdIncomeErrorNotDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Existing loans monthly payment at 100001 should show error for 200000 income")
    public void existingLoansPayment_100001_shouldShowError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setSingleEarnerHouseholdIncome(200000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(100001);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isExistingLoansMonthlyPaymentErrorDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Existing loans monthly payment at 100000 should not show error for 200000 income")
    public void existingLoansPayment_100000_shouldNotShowError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setSingleEarnerHouseholdIncome(200000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(100000);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isExistingLoansMonthlyPaymentErrorNotDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Existing loans monthly payment at 300001 should show error for 500000 income")
    public void existingLoansPayment_300001_shouldShowError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setSingleEarnerHouseholdIncome(500000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(300001);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isExistingLoansMonthlyPaymentErrorDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Existing loans monthly payment at 300000 should not show error for 500000 income")
    public void existingLoansPayment_300000_shouldNotShowError() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setSingleEarnerHouseholdIncome(500000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(300000);

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isExistingLoansMonthlyPaymentErrorNotDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Happy path SingleHouseHold: valid inputs calculation results should be displayed")
    public void happyPathSingle_shouldShowResults() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setPropertyValue(5000000);
        loanCalculatorPage.setAge(18);
        loanCalculatorPage.setSingleEarnerHouseholdIncome(193000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(10000);
        loanCalculatorPage.setBankAccountBalanceInput(100000);
        loanCalculatorPage.clickCalculate();

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isLoanResultsDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Happy path MultiHouseHold: valid inputs calculation results should be displayed")
    public void happyPathMulti_shouldShowResults() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setPropertyValue(5000000);
        loanCalculatorPage.setAge(18);
        loanCalculatorPage.setMultiEarnerHouseholdIncome(290000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(10000);
        loanCalculatorPage.setBankAccountBalanceInput(100000);
        loanCalculatorPage.clickCalculate();

        // Then
        Assertions.assertThat(
                loanCalculatorPage.isLoanResultsDisplayedAfterWaiting()
        ).isTrue();
    }

    @Test(description = "Loan amount should increase when property value increases")
    public void loanAmount_shouldIncrease_whenPropertyValueIncreases() {

        // Given
        loadPageAndAcceptCookies();

        loanCalculatorPage.setAge(30);
        loanCalculatorPage.setSingleEarnerHouseholdIncome(600000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(0);
        loanCalculatorPage.setBankAccountBalanceInput(0);

        //When
        int loan1 = loanCalculatorPage.recalculateAfterSettingPropertyValue(5000000);
        int loan2 = loanCalculatorPage.recalculateAfterSettingPropertyValue(10000000);

        // Then
        Assertions.assertThat(loan2).isGreaterThan(loan1);
    }

    @Test(description = "Loan amount should increase when household income increases")
    public void loanAmount_shouldIncrease_whenHouseholdIncomeIncreases() {

        // Given
        loadPageAndAcceptCookies();

        loanCalculatorPage.setAge(30);
        loanCalculatorPage.setPropertyValue(50_000_000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(10);
        loanCalculatorPage.setBankAccountBalanceInput(10);

        // When
        int loan1 = loanCalculatorPage.recalculateAfterSettingSingleEarnerIncome(300_000);
        int loan2 = loanCalculatorPage.recalculateAfterSettingSingleEarnerIncome(600_000);

        // Then
        Assertions.assertThat(loan2).isGreaterThan(loan1);
    }

    @Test(description = "Loan amount should decrease when existing loans monthly payment increases")
    public void loanAmount_shouldDecrease_whenExistingLoansMonthlyPaymentIncreases() {

        // Given
        loadPageAndAcceptCookies();

        loanCalculatorPage.setAge(30);
        loanCalculatorPage.setPropertyValue(50_000_000);
        loanCalculatorPage.setSingleEarnerHouseholdIncome(500_000);
        loanCalculatorPage.setBankAccountBalanceInput(0);

        // When
        int loan1 = loanCalculatorPage.recalculateAfterSettingExistingLoansMonthlyPayment(10_000);
        int loan2 = loanCalculatorPage.recalculateAfterSettingExistingLoansMonthlyPayment(50_000);

        // Then
        Assertions.assertThat(loan2).isLessThan(loan1);
    }

    @Test(description = "Loan amount should decrease when credit limit increases")
    public void loanAmount_shouldDecrease_whenCreditLimitIncreases() {

        // Given
        loadPageAndAcceptCookies();

        loanCalculatorPage.setAge(30);
        loanCalculatorPage.setPropertyValue(50_000_000);
        loanCalculatorPage.setSingleEarnerHouseholdIncome(500_000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(0);

        // When
        int loan1 = loanCalculatorPage.recalculateAfterSettingCreditLimit(0);
        int loan2 = loanCalculatorPage.recalculateAfterSettingCreditLimit(2_000_000);

        // Then
        Assertions.assertThat(loan2).isLessThan(loan1);
    }

    @Test(description = "THM should decrease when payment protection insurance is selected")
    public void thm_shouldDecrease_whenPaymentProtectionInsuranceIsSelected() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setAge(30);
        loanCalculatorPage.setPropertyValue(50_000_000);
        loanCalculatorPage.setSingleEarnerHouseholdIncome(600_000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(0);
        loanCalculatorPage.setBankAccountBalanceInput(0);

        // When
        double thmWithout = loanCalculatorPage.recalculateAfterSettingPaymentProtectionInsurance(false);
        double thmWith = loanCalculatorPage.recalculateAfterSettingPaymentProtectionInsurance(true);

        // Then
        Assertions.assertThat(thmWith).isLessThan(thmWithout);
    }

    @Test(description = "Loan amount should increase when Babavaro is selected")
    public void loanAmount_shouldIncrease_whenBabavaroIsSelected() {

        // Given
        loadPageAndAcceptCookies();

        // When
        loanCalculatorPage.setAge(30);
        loanCalculatorPage.setPropertyValue(50000000);
        loanCalculatorPage.setSingleEarnerHouseholdIncome(250000);
        loanCalculatorPage.setExistingLoansMonthlyPayment(0);
        loanCalculatorPage.setBankAccountBalanceInput(0);

        int loanWithout = loanCalculatorPage.recalculateAfterSettingBabavaro(false);
        int loanWith = loanCalculatorPage.recalculateAfterSettingBabavaro(true);

        // Then
        Assertions.assertThat(loanWith).isGreaterThan(loanWithout);
    }

    // *** Helper methods ***
    
    private void loadPageAndAcceptCookies() {
        driver.get(TestConstants.CALCULATOR_PAGE_URL);
        cookiePopup.waitForCookiePopupToBeDisplayed();
        cookiePopup.clickOnCookieAcceptButton();
        cookiePopup.waitForCookiePopupToDisappear();
    }
}
