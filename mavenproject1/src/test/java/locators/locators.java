package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.api.common.Value;

public class locators {

	public static void main(String[] args) {
    WebDriver driver=new ChromeDriver();
    
    //id
    driver.findElement(By.id("a-page"));
    
    //name
    driver.findElement(By.name("google-site-verification"));
    
    //classname
    driver.findElement(By.className("a-carousel-row-inner"));
    
    //linktext
    driver.findElement(By.linkText("dns-prefetch"));
    
    //tagname
    driver.findElement(By.tagName("input"));
    
    //css selector:cascading style sheet
    //1) tagname and id_value
    //tagname#id_value
    driver.findElement(By.cssSelector("nav#shortcut-menu"));
    
    //2)tagname and Value of class
    //taganame.valueof.class
    driver.findElement(By.cssSelector("a-carousel-col a-carousel-right.celwidget"));
    
    //3)tagName and attribute
    //tagName[attribute="value"]
    driver.findElement(By.cssSelector("div[data-csa-c-action=\"herotatorLeftArrow\"]"));
    
    //4)tagName and multip attribute
    //TagName[attribute="value"][attribute="value"][attribute="value"]
    driver.findElement(By.cssSelector(" div[id=rhf][role=complementary]"));
	}
}
