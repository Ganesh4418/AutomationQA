
package com.demowebshop.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "src/test/resources/features",

        glue = {
                "com.demowebshop.stepdefinitions",
                "com.demowebshop.hooks"
        },

        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber-report.json"
        },

        tags = "@FailureDemo",

        monochrome = true,

        dryRun = false
)

public class TestRunner extends AbstractTestNGCucumberTests {

}
