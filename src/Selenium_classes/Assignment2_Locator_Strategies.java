package Selenium_classes;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/*
 * Assignment 2 – Locator Strategies
6.	Find one element each using ID, name, className and tagName.
7.	Find a link using linkText and partialLinkText.
8.	Write two CSS selector examples and two XPath examples.
9.	For every locator, record the HTML attribute or text used.

 */
public class Assignment2_Locator_Strategies {
	public static void main(String[] args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		String python_site = "https://www.python.org/";
		String pandas_search_URL = "https://www.python.org/search/?q=pandas&submit=";
		String docs_url = "https://docs.python.org/3/";
		String builtin_ref_url = "https://docs.python.org/3/builtins/index.html";
		String library_ref_url = "https://docs.python.org/3/library/index.html";
		String tc_Pass = "TC_PASSED";
		String tc_Fail = "TC_FAILED";
		
		try {
			driver.navigate().to(python_site);
			driver.manage().window().maximize();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
			WebElement search_box = wait.until(ExpectedConditions.elementToBeClickable(
					By.id("id-search-field")));
			search_box.sendKeys("pandas");
			WebElement pandas_search = driver.findElement(By.name("submit"));
			pandas_search.click();
			String current_pandas_search_URL = driver.getCurrentUrl();
			if(current_pandas_search_URL.equals(pandas_search_URL)) {
				System.out.println("User in Pandas Search results page"+" - "+tc_Pass);
			}else {
				System.out.println("User not in pandas search results page"+" - "+tc_Fail);
			}
			
			WebElement docs_page = driver.findElement(By.className("docs-meta"));
			docs_page.click();
			String docs_page_url = driver.getCurrentUrl();
			if(docs_page_url.equals(docs_url)) {
				System.out.println("User lands in Python Docs page"+" - "+tc_Pass);
			}else {
				System.out.println("User not in Python Docs page"+" - "+tc_Fail);
				System.out.println("Actual Page: "+docs_page_url);
			}
			
			List<WebElement> list_items = driver.findElements(By.tagName("li"));
			System.out.println("Total links in the page: "+list_items.size());
			
			WebElement tutorial_link = driver.findElement(By.linkText("Tutorial"));
			tutorial_link.click();
			WebElement tutorial_text = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.cssSelector("section[id='the-python-tutorial'] h1")));
			String current_tutorial_text = tutorial_text.getText();
			if(current_tutorial_text.equals("The Python Tutorial")) {
				System.out.println("User in python tutorial page"+" - "+tc_Pass);
			}else {
				System.out.println("User not in python tutorial page"+" - "+tc_Fail);
				System.out.println(current_tutorial_text);
			}
			
			
			driver.navigate().back();
			System.out.println("User clicked Back Button"+" - "+tc_Pass);
			System.out.println("Current URL: "+driver.getCurrentUrl());
			
			WebElement builtin_ref_link = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.partialLinkText("Built-ins")));
			builtin_ref_link.click();
			System.out.println("User in Python built in reference page"+" - "+tc_Pass);
			String current_builtin_ref_url = driver.getCurrentUrl();
			if(builtin_ref_url.equals(current_builtin_ref_url)) {
				WebElement builtin_ref_header = wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.cssSelector("section[id='python-built-ins-reference'] h1")));
				String current_builtin_ref_header = builtin_ref_header.getText();
				if(current_builtin_ref_header.equals("Python built-ins reference")) {
					System.out.println("Python built-in heading is present"+" - "+tc_Pass);
				}else {
					System.out.println("Python built-in heading is not present"+" - "+tc_Fail);
					System.out.println("Actual Text: "+current_builtin_ref_header);
				}
			}else {
				System.out.println("User not in Built-in References page"+" - "+tc_Fail);
			}
			
			driver.navigate().back();
			
			String current_back_navigation_url = driver.getCurrentUrl();
			if(current_back_navigation_url.equals(docs_url)) {
				System.out.println("User clicked Back Button"+" - "+tc_Pass);
				System.out.println("User went back to python Doc page"+" - "+tc_Pass);
			}else {
				System.out.println("User clicked Back Button but not navigated correct page"+" - "+tc_Fail);
				System.out.println("Actual URL: "+driver.getCurrentUrl());
			}
			
			WebElement library_ref_link = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//a[text()='Library reference']")));
			library_ref_link.click();
			String current_library_ref_url = driver.getCurrentUrl();
			System.out.println(current_library_ref_url);
			if(current_library_ref_url.equals(library_ref_url)) {
				System.out.println("User is in Library references page"+" - "+tc_Pass);
				WebElement library_ref_header = wait.until(ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//section[@id='the-python-standard-library']/h1")));
				String current_library_ref_header = library_ref_header.getText();
				if(current_library_ref_header.equals("The Python standard library")) {
					System.out.println("Library references Header is present"+" - "+tc_Pass);
				}else {
					System.out.println("Library references Header is not present"+" - "+tc_Fail);
					System.out.println("Actual Text: "+current_library_ref_header);
				}
			}else {
				System.out.println("User not in Library references page"+" - "+tc_Fail);
				
			}			
		}
		catch (Exception e) {
			System.out.println("Below is the error: ");
			//System.out.println(e.getMessage());
			e.printStackTrace();
		}finally {
			driver.quit();
		}
		
	}

}
