package testpackage;

import org.testng.annotations.Test;

import basepackage.WikipediaBaseClass;
import pagepackage.WikipediaPageClass;
import utilities.WikipediaExcelUtilities;

public class WikipediaTestClass extends WikipediaBaseClass {
	@Test
	public void verifyWikipediaSearch() throws Exception{
		WikipediaPageClass ob =new WikipediaPageClass(driver);
		String xl= "C:\\Users\\HP\\Desktop\\\\wikipediaexcel.xlsx";
		String sheet = "Sheet1";
		int rowCount=WikipediaExcelUtilities.getRowCount(xl,sheet);
		for(int i=1;i<=rowCount;i++) {
			String searchText=WikipediaExcelUtilities.getCellValue(xl, sheet, i, 0);
			String language=WikipediaExcelUtilities.getCellValue(xl, sheet, i, 1);
			
			System.out.println("Search Text:"+searchText);
			System.out.println("Language:"+ language);
			ob.enterSearchText(searchText);
			ob.selectLanguage(language);
			ob.clickSearch();
	        driver.navigate().back();
	        Thread.sleep(2000);
			
					
		}
		}}
