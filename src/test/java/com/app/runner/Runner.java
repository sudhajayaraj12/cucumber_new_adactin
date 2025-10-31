package com.app.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Administrator\\Downloads\\Cucumber_Sepnew\\Cucumber_Sep\\src\\test\\java\\com\\app\\feature", 
glue = "com.app.stepdefinition",
tags = "@adactin")

public class Runner {

}
