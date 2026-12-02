SauceDemo Automation Framework

Project Overview

This project is a Selenium automation framework developed using Java, Maven, and TestNG. It automates important functional scenarios across two web applications using the Page Object Model (POM) design pattern.

Applications Tested

SauceDemo: https://www.saucedemo.com/

The Internet: https://the-internet.herokuapp.com/

Technologies Used

Java 25

Selenium WebDriver 4.54.0

TestNG 7.12.0

Maven

Apache POI (Excel data-driven testing)

ExtentReports (HTML reporting)

Git and GitHub

IntelliJ IDEA

Framework Features

Page Object Model (POM)

Explicit waits

Data-driven login testing using Excel

TestNG test execution

Screenshot capture on test failure

HTML execution reports using ExtentReports

Maven project configuration

Test Scenarios

Login functionality with valid and invalid credentials

Product and cart functionality

Checkbox and dropdown functionality

Add and remove elements

Dynamic loading

JavaScript alerts

Test Execution

Run the tests using IntelliJ IDEA:

Open the Maven tool window.

Expand Lifecycle.

Double-click test.

Test Results

Latest completed execution:

Total test cases: 37

Passed: 37

Failed: 0

Skipped: 0

Project Structure

src/main/java/pages – Page Object classes

src/test/java/tests – TestNG test classes

src/test/java/base – Base test setup

src/test/java/utils – Excel and reporting utilities

src/test/java/listeners – Test listener and screenshot handling

src/test/resources/testdata – Excel test data

test-output – HTML execution report

screenshots – Failure screenshots

Author

 Kavitha M. -QA Automation Testing Project
