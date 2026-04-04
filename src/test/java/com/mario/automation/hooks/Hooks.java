package com.mario.automation.hooks;

import com.mario.automation.core.DriverFactory;
import com.mario.automation.core.DriverManager;
import com.mario.automation.utils.Logs;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.ThreadContext;

public class Hooks {

    @Before
    public void beforeHooks(Scenario scenario) {
        final String scenarioName = scenario.getName().replaceAll(" ", "_");
        ThreadContext.put("testName", scenarioName);
        Logs.info(this.getClass(), "Started Scenario: %s", scenarioName);
        DriverManager.setDriver(DriverFactory.buildDriver());
    }

    @After
    public void afterHooks(Scenario scenario) {
        if (scenario.isFailed()) {
            Logs.error(this.getClass(), "Failed Scenario: %s", scenario.getName());
            // Future task: Add Screenshot
        }
        DriverManager.killDriver();
        ThreadContext.clearAll();
    }

}
