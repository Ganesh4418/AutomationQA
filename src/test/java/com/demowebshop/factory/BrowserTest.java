package com.demowebshop.factory;

public class BrowserTest {

    public static void main(String[] args) {

        DriverFactory.initDriver();

        try {
            DriverFactory.getDriver().get(
                    "https://demowebshop.tricentis.com/"
            );

            System.out.println(
                    DriverFactory.getDriver().getTitle()
            );

        } finally {

            DriverFactory.quitDriver();
        }
    }
}