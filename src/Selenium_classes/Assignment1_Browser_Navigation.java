package Selenium_classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


/*
 * Assignment 1 – Browser and Navigation
1.	Launch Chrome and open Selenium's official website.
2.	Print title and URL.
3.	Open a second website using navigate().to().
4.	Demonstrate back(), forward() and refresh().
5.	Explain close() versus quit().
 */
public class Assignment1_Browser_Navigation {
	public static void main(String[] args) throws InterruptedException{
		
		WebDriver driver = new ChromeDriver();
		String selenium_site = "https://www.selenium.dev/";
		String python_site = "https://www.python.org/";
		
		try {
			driver.navigate().to(selenium_site);
			driver.manage().window().maximize();
			String current_title = driver.getTitle();
			String current_URL = driver.getCurrentUrl();
			System.out.println(current_title);
			System.out.println(current_URL);
			driver.navigate().to(python_site);
			driver.navigate().back();
			driver.navigate().forward();
			driver.navigate().refresh();
			
		}
		catch (Exception e) {
			System.out.println("Below is the error: ");
			System.out.println(e.getMessage());
		}finally {
			driver.quit(); // Closes the entire webdriver, terminates all web sessions
			//driver.close(); // Close only the specific tab or window
		}
	}

}
