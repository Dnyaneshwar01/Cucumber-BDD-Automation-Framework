$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("file:src/test/java/features/test.feature");
formatter.feature({
  "name": "MP Search Mutliple Company using Data Table",
  "description": "",
  "keyword": "Feature"
});
formatter.scenario({
  "name": "Search company with filter",
  "description": "",
  "keyword": "Scenario",
  "tags": [
    {
      "name": "@Test"
    }
  ]
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "Setup the browser",
  "keyword": "Given "
});
formatter.match({
  "location": "stepDefination.setup_the_browser()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User logged in to marketplace with \"\u003cBuyer\u003e\" user",
  "keyword": "And "
});
formatter.match({
  "location": "stepDefination.user_logged_in_to_marketplace_with_user(String)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User search the company and validate following orgs",
  "rows": [
    {
      "cells": [
        "Vendor",
        "JB Industries"
      ]
    },
    {
      "cells": [
        "Buyer",
        "Asite STD"
      ]
    }
  ],
  "keyword": "And "
});
formatter.match({
  "location": "stepDefination.user_different_company(DataTable)"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Logout form marketplace",
  "keyword": "And "
});
formatter.match({
  "location": "stepDefination.logout_form_marketplace()"
});
formatter.result({
  "error_message": "org.openqa.selenium.TimeoutException: Expected condition failed: waiting for visibility of element located by By.cssSelector: [id\u003d\u0027dropdownBasic2\u0027] [class\u003d\u0027user-details\u0027] (tried for 2 second(s) with 500 milliseconds interval)\nBuild info: version: \u00274.14.1\u0027, revision: \u002703f8ede370\u0027\nSystem info: os.name: \u0027Windows 11\u0027, os.arch: \u0027amd64\u0027, os.version: \u002710.0\u0027, java.version: \u002721.0.8\u0027\nDriver info: org.openqa.selenium.chrome.ChromeDriver\nCapabilities {acceptInsecureCerts: false, browserName: chrome, browserVersion: 143.0.7499.41, chrome: {chromedriverVersion: 143.0.7499.40 (c23ff452476d..., userDataDir: C:\\Users\\Ubale\\AppData\\Loca...}, fedcm:accounts: true, goog:chromeOptions: {debuggerAddress: localhost:49884}, goog:processID: 9064, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:49884/devtoo..., se:cdpVersion: 143.0.7499.41, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}\nSession ID: 796bdde33dcb42af27d85fba48a31ab3\r\n\tat org.openqa.selenium.support.ui.WebDriverWait.timeoutException(WebDriverWait.java:84)\r\n\tat org.openqa.selenium.support.ui.FluentWait.until(FluentWait.java:230)\r\n\tat utility.Common.waitUntilElementLocated(Common.java:18)\r\n\tat TestScripts.marketPlaceTestScripts.logoutFormMarketplace(marketPlaceTestScripts.java:20)\r\n\tat stepDefination.stepDefination.logout_form_marketplace(stepDefination.java:27)\r\n\tat ✽.Logout form marketplace(file:src/test/java/features/test.feature:10)\r\n",
  "status": "failed"
});
formatter.after({
  "status": "passed"
});
});