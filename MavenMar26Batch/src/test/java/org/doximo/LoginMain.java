package org.doximo;

public class LoginMain extends BaseClass {

	public static void main(String[] args) {
		//call methods only
		
		launchbrowser();      //err:extends BaseClass
		
		maximizeWindow();
		
		loadUrl("https://www.demoblaze.com/index.html");
		
		//create obj
		LoginPagePojoClass l=new LoginPagePojoClass();
		
		btnlogin(l.getLoginIn().get(0));
		types(l.getTxtUser().get(0),"aksh");   //get(0) for list
		
		types(l.getTxtPass().get(0),"aks");
		btnlogin(l.getBtn().get(0))  ;
        
		
	}

}
