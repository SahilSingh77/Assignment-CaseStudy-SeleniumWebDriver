package com.assignment;

import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class CaseStudy14 {
	WebDriver driver;

	@Test
	public void dropdown() throws Exception {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/campaign/landing.php");
		automateDropdown();
	}

	public void automateDropdown() throws Exception {
		WebElement dayDropdown = driver.findElement(By.id("day"));
		Select daySelect = new Select(dayDropdown);
		daySelect.selectByIndex(4);
		String selectedDay = daySelect.getFirstSelectedOption().getText();
		System.out.println("5th Date Dropdown Item: " + selectedDay);
		
		WebElement monthDropdown = driver.findElement(By.id("month"));
		Select monthSelect = new Select(monthDropdown);
		
		LocalDate currentDate = LocalDate.now();
		int currentMonth = currentDate.getMonthValue();
		monthSelect.selectByIndex(currentMonth);
		
		String selectedMonth = monthSelect.getFirstSelectedOption().getText();
        System.out.println("Current Month: " + selectedMonth);

        WebElement yearDropdown = driver.findElement(By.id("year"));
        Select yearSelect = new Select(yearDropdown);

        int previousYear = currentDate.getYear() - 1;
        yearSelect.selectByVisibleText(String.valueOf(previousYear));

        String selectedYear = yearSelect.getFirstSelectedOption().getText();
        System.out.println("Previous Year: " + selectedYear);

        Thread.sleep(2000);
     }        
}

