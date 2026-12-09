
package com.demowebshop.utilities;

public class ScenarioContext {

    private static String sheetName;

    private static String testCaseId;

    private static String actualResult;

    public static void setTestCase(
            String sheet,
            String id) {

        sheetName = sheet;

        testCaseId = id;

        actualResult = null;
    }

    public static String getSheetName() {

        return sheetName;
    }

    public static String getTestCaseId() {

        return testCaseId;
    }

    public static void setActualResult(
            String result) {

        actualResult = result;
    }

    public static String getActualResult() {

        return actualResult;
    }

    public static void clear() {

        sheetName = null;

        testCaseId = null;

        actualResult = null;
    }
}
