package com.cucumtestrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(features= {"src/test/resources/Feature/demoblaze.feature"},
glue={"com.cucumstepdefinition"},dryRun=false,monochrome=true,
plugin= {"pretty"})

public class TestRunner {

}
  

