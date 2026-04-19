package testlistener;

import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

import logger.LoggerInstances;

public class CucumberTestListener implements ITestListener {

    Logger log = LoggerInstances.getLoggerInstance();

    @Override
    public void onTestStart(ITestResult result) {
        log.info(" Starting Test : " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info(" Test case Passed : " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error(" Test case Failed : " + result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn(" Test case Skipped : " + result.getName());
    }

}
