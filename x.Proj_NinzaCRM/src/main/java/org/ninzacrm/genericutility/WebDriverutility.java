package org.ninzacrm.genericutility;



import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverutility {
	
	/**
	 * This method is used to maximize the browser window.
	 * @param driver
	 */

	 public void toMaximize(WebDriver driver) {
		 
		 //maximize browser
		 driver.manage().window().maximize();
		 
	 }
	 public void tominimize(WebDriver driver) {
		 
		 //maximize browser
		 driver.manage().window().minimize();
		 
	 }
	 
	 public void tofullscreen(WebDriver driver) {
		 
		 //fullScreen browser
		 driver.manage().window().fullscreen();
		 
	 }
	 /**
	  * This method is used to set browser height and width
	  * @param driver
	  * @param width
	  * @param height
	  */
		 
		 public void togetsize(WebDriver driver,int width,int height) {
			 
			 Dimension d = new Dimension(width, height);
			 
			 driver.manage().window().setSize(d);
			 
		 }
		 /**
		  * This method is used to capture height and width of the browser
		  * @param driver
		  * @return
		  */
		 public Dimension toGetSize(WebDriver driver) {
			 
			 Dimension result = driver.manage().window().getSize();
			 
			 return result;
			 
		 }
		 /**
		  * This method is used to setPosition x and y
		  * @param driver
		  * @param X
		  * @param Y
		  */
		 public void tosetposition(WebDriver driver,int X,int Y) {
			Point p = new Point(X, Y);
			driver.manage().window().setPosition(p);
		 }
		 /**
		  * This method is used to capture x,y coordinate  of the browser
		  * @param driver
		 * @return 
		  */
		 
		 public Point togetposition(WebDriver driver) {
			 
			 Point p = new Point(500, 500);
			 Point result = driver.manage().window().getPosition();
			 return result;
			 
			
		 }
		 /**
		  * This method is used to find the element by index method.
		  * @param element
		  * @param index
		  */
		 
		 public void toSelectbyIndex(WebElement element,int index) {
			 Select sc = new Select(element);
			 sc.selectByIndex(index);
		 }
		 
		 /**
		  * This method is used to find the element by value method.
		  * @param element
		  * @param value
		  */
		 
		 public void toSelectbyvalue(WebElement element,String value) {
			 Select sc = new Select(element);
			 sc.selectByValue(value);
		 }
		 /**
		  * This method is used to find the element by text method.
		  * @param element
		  * @param text
		  */
		 public void toSelectbyVisibleText(WebElement element,String text) {
		 Select sc = new Select(element);
		 sc.selectByVisibleText(text);
		 }
		 /**
		  * This method is used to scroll by amount.
		  * @param driver
		  * @param x
		  * @param y
		  */
		 
		 public void toScrollByAmount(WebDriver driver,int x , int y) {
			 Actions act = new Actions(driver);
			 act.scrollByAmount(0, 700);
			 
		 }
		 /**
		  * This method is used to scroll by element.
		  * @param driver
		  * @param element
		  */
		 
		 public void toScrollByElement(WebDriver driver,WebElement element) {
			 Actions act = new Actions(driver);
			 act.scrollToElement(element);
		 }
		 /**
		  * This method is used to move driver control from window.
		  * @param driver
		  * @param element
		  */
			 
			 public void toMoveToElement(WebDriver driver,WebElement element) {
			 Actions act = new Actions(driver);
			 act.moveToElement(element).perform();
			 
			 }
			 
			 public void toSwitchTo(WebDriver driver,String WindowTitle) {
				 Set<String> allsessionID = driver.getWindowHandles();
				 for(String string : allsessionID) {
					 driver.switchTo().window(string);
					 String title = driver.getTitle();
					 if(title.contains(WindowTitle)) {
						 break;
				 }
			 }
			 }
			 public void toImplicitlyWait(WebDriver driver, int i) {
				// TODO Auto-generated method stub
				
			 }
				 }
				 
	

