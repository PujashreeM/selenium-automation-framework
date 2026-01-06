//package com.demo.utils;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//
//public class ExtentManager {
//
//    private static ExtentReports extent;
//
//    // Default report file path
//    private static final String DEFAULT_REPORT_PATH = "test-output/ExtentReport.html";
//
//    // Get instance with default report
//    public static ExtentReports getInstance() {
//        return getInstance(DEFAULT_REPORT_PATH);
//    }
//
//    // Get instance with custom report name/path
//    public static ExtentReports getInstance(String reportPath) {
//        if (extent == null) {
//            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
//
//            // Customize report
//            reporter.config().setReportName("Automation Test Results");
//            reporter.config().setDocumentTitle("QA Automation Report");
//
//            extent = new ExtentReports();
//            extent.attachReporter(reporter);
//
//            // Add system info
//            extent.setSystemInfo("Tester", "Baby");
//            extent.setSystemInfo("Environment", "QA");
//        }
//        return extent;
//    }
//
//    public static ExtentReports getExtent() {
//        return extent;
//    }
//
//}
