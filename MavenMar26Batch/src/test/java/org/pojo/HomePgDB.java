
//validate 9 products 
//assert
//scenario:NAVIGATE TO HOMEPAGE
//Validate 9 products
//given 
//when then changes
//key actions
//done
package org.pojo;
import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

	public class HomePgDB extends BaseClass {
		
		public HomePgDB() {
			PageFactory.initElements(driver, this);   //PageFactory-->Class
		}							                //driver err:use extends keyword

		//pagewise locators
		
		@FindBy(id="login2")  //declare webelement as private
		private WebElement loginIn;  //no need of list<WebElement>.we are finding single webelement here
		
		 @FindBy(id="loginusername")
		 private WebElement txtUser;
		 
		 @FindBy(id="loginpassword")
		 private WebElement txtPass;
		 
		 @FindBy(xpath="//button[@onclick='logIn()']")
		 private WebElement btn;
		 
		 //homepage pojo class
		 
      @FindBy(id="nameofuser")
       private WebElement homepage;

		 @FindBy(linkText="prod.html?idp_=1\"")
		 private WebElement product;
		 
		 @FindBy(xpath="//a[@onclick='addToCart(1)'")
         private WebElement cart;
		 
		 
		 public WebElement getLoginIn() {
			 return loginIn;
		 }

		public WebElement getTxtUser() {
			 return txtUser;
		 }

		 public WebElement getTxtPass() {
			 return txtPass;
		 }

		 public WebElement getBtn() {
			 return btn;
		 }
		 
		 public WebElement getHomepage() {
				return homepage;
			}

		
		 public WebElement getProduct() {
			 return product;
		 }
	
		 public WebElement getCart() {
				return cart;
			}

	
	}



