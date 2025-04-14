package TestNG;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import org.testng.annotations.Test;

public class day1 {

    @Parameters({"URL","Password"})
    @Test
    public void Demo(String userurl, String pass) {
        System.out.println("TestNG Applications Demo Day1");
        System.out.println(userurl);
        System.out.println(pass);
    }

    @BeforeClass
    @Test
    public void secondTest() {
        System.out.println("Before class::  Second Test Cases Day1");
    }

    @AfterTest
    public void aftertest() {
        System.out.println("After Test:: "+ "Day1");
    }
}
