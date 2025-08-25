package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PimPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Add Employee Elements
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button")
    private WebElement addButton;

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input")
    private WebElement employeeIdInput;

    @FindBy(css = "button[type='submit']")
    private WebElement saveButton;

    @FindBy(xpath = "//a[text()='Job']")
    private WebElement jobTabLink;

    @FindBy(css = ".oxd-select-wrapper") // This locator might need to be more specific
    private WebElement jobTitleDropdown;

    // Search Elements
    @FindBy(xpath = "//label[text()='Employee Id']/../following-sibling::div/input")
    private WebElement searchEmployeeIdInput;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(css = ".oxd-table-card .oxd-table-cell:nth-child(2)")
    private WebElement firstRecordIdCell;

    @FindBy(css = "i.bi-trash")
    private WebElement deleteIcon;

    @FindBy(css = "button.oxd-button--label-danger")
    private WebElement confirmDeleteButton;

    @FindBy(xpath = "//span[text()='No Records Found']")
    private WebElement noRecordsFoundMessage;

    @FindBy(xpath = "//a[text()='Employee List']")
    private WebElement employeeListLink;


    public PimPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    public void createEmployee(String firstName, String lastName, String employeeId) {
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
        wait.until(ExpectedConditions.visibilityOf(firstNameInput)).sendKeys(firstName);
        lastNameInput.sendKeys(lastName);

        WebElement eidInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.oxd-input-group > div:nth-child(2) > input.oxd-input")
        ));
        eidInput.clear();
        eidInput.sendKeys(employeeId);

        saveButton.click();
    }

    public String searchAndGetFirstRecordId() {
        String employeeId = wait.until(ExpectedConditions.visibilityOf(searchEmployeeIdInput)).getAttribute("_value");
        wait.until(ExpectedConditions.visibilityOf(employeeListLink)).click();
        wait.until(ExpectedConditions.visibilityOf(searchEmployeeIdInput)).sendKeys(employeeId);
        searchButton.click();
        String text = null;
        try{
            text = wait.until(ExpectedConditions.visibilityOf(firstRecordIdCell)).getText();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return text;
    }

    public void deleteFirstRecord() {
        wait.until(ExpectedConditions.elementToBeClickable(deleteIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton)).click();
    }

    public boolean isNoRecordsFoundVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(noRecordsFoundMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}