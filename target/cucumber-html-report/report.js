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
  "keyword": "Then "
});
formatter.match({
  "location": "stepDefination.user_different_company(DataTable)"
});
formatter.result({
  "error_message": "java.lang.ClassCastException: class java.util.Collections$UnmodifiableRandomAccessList cannot be cast to class java.util.Map (java.util.Collections$UnmodifiableRandomAccessList and java.util.Map are in module java.base of loader \u0027bootstrap\u0027)\r\n\tat stepDefination.stepDefination.user_different_company(stepDefination.java:35)\r\n\tat ✽.User search the company and validate following orgs(file:src/test/java/features/test.feature:7)\r\n",
  "status": "failed"
});
formatter.step({
  "name": "Logout form marketplace",
  "keyword": "And "
});
formatter.match({
  "location": "stepDefination.logout_form_marketplace()"
});
formatter.result({
  "status": "skipped"
});
formatter.after({
  "status": "passed"
});
});