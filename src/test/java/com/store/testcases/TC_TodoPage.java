package com.store.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.store.pageobject.TodoPage;

public class TC_TodoPage extends BaseClass {

    TodoPage todo;

    @BeforeMethod
    public void setupPage() {
//        System.out.println("TestClass driver: " + BaseClass.driver);
//        System.out.println("TestClass wait: " + BaseClass.wait);
//
//        todo = new TodoPage(BaseClass.driver, BaseClass.wait);
    	
    	todo=new TodoPage(driver,wait);
    }

    @Test
    public void verifyPageOpen() {
        todo.openTodoPage();
        todo.clickNewButton();
        todo.switchToFrame("ifrmodal2");
    }
}