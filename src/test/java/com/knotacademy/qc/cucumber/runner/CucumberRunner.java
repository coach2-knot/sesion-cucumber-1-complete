package com.knotacademy.qc.cucumber.runner;

import static io.cucumber.junit.platform.engine.Constants.*;
import org.junit.platform.suite.api.*;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("com.knotacademy.qc.cucumber")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.knotacademy.qc.cucumber.steps")
@ConfigurationParameter(key = FEATURES_PROPERTY_NAME, value = "src/test/resources/features")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-report.html")
public class CucumberRunner {
}
