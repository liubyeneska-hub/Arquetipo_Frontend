package com.base.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.base.steps",
                "com.base.hooks"
        },
        plugin = {
                "pretty",
                "hmtl:build/reports/cucumber/cucumber.html",
                "json:build/reports/cucumber/cucumber.json"
        },
        monochrome = true
)
public class runners {
}
