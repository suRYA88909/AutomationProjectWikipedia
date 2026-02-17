package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class WikipediaPageClass {
	WebDriver driver;
	
	//search input box
	
	@FindBy(id="searchInput")
	WebElement searchInput;
	
	// Language dropdown
	@FindBy(id="searchLanguage")
    WebElement languageDropdown;
	
	//search button
	@FindBy(xpath="//button[@type='submit']")
	WebElement searchButton;
	
	// constructor
	public WikipediaPageClass (WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//Enter search text
	public void enterSearchText(String text) {
		searchInput.sendKeys(text);
	}
	// select language
	public void selectLanguage(String language) {
		Select select=new Select(languageDropdown);
		select.selectByVisibleText(language);
	}
	//click search button
	public void clickSearch() {
		searchButton.click();
	}}
