package com.tring.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "classpath:feature",
        glue = "com.tring.stepDefs",
        plugin = {"pretty", "html:target/cucumber-junit-reports.html"},
        monochrome = true
)
public class CucumberJUnitRunner {
}
