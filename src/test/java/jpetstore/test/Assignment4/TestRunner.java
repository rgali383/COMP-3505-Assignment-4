package jpetstore.test.Assignment4;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("jpetstore/test/Assignment4/features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "jpetstore.test.Assignment4.steps")
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME, 
        value = "html:target/cucumber-reports.html"
)
public class TestRunner {
}