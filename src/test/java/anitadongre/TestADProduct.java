package anitadongre;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class TestADProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(5));
		driver.manage().window().maximize();
		
		driver.get("https://www.anitadongre.com/grassroot-by-anita-dongre/clothing/co-ord-sets/frodo-handwoven-jamdani-kurta-set---ivory-S25KR3_IVRY.html");
		WebElement eleshortDes = driver.findElement(By.xpath("//div[@class='col-11']/h1"));
		String shortDes = eleshortDes.getText();
		System.out.println(shortDes + "\n");
		
		WebElement eleDes = driver.findElement(By.xpath("//div[@class='pdp-main__section no-border']//div[5]"));
		String fullDes = eleDes.getText();
		System.out.println(fullDes + "\n");
		
		//div[@class='pdp-main__section no-border']//div[contains(@class,'clearfix')]
		//div[@class='pdp-main__section no-border']//div[3]
		
		WebElement eleprice = driver.findElement(By.xpath("//div[@class='pdp-main__section no-border']//div[contains(@class,'clearfix') and contains(@class,'strike-through')]\r\n"
				+ ""));
		String Price = eleprice.getText();
		System.out.println("Product price = " + Price + "\n");
		/*
		WebElement eledisprice = driver.findElement(By.xpath("//div[@class='flex middle-xs price']/span[1]"));
		String DiscountedPrice = eledisprice.getText();
		System.out.println("Discounted Product price = " + DiscountedPrice + "\n");

		WebElement eledecount = driver.findElement(By.xpath("//div[@class='flex middle-xs price']/span[3]"));
		String Disocunt = eledecount.getText();
		System.out.println("Disocunt = " + Disocunt + "\n");

		List<WebElement> elesize = driver.findElements(
				By.xpath("//button[contains(@class,'size-item') and not(contains(@class,'outofstock'))]//span"));
		System.out.println(elesize.size() + "\n");
		for (int i = 0; i < elesize.size(); i++) {
			WebElement sizeName = elesize.get(i);
			System.out.print(sizeName.getText() + " ");
		}
		System.out.println("\n");		
		List<WebElement> eleReadytoShip = driver.findElements(
				By.xpath("//div[@class='flex flex-wrap no-scrollbar size-selector-wrapper']//button//img"));

		int readyToShip = eleReadytoShip.size();
		System.out.println(readyToShip > 0 ? "Yes" : "No");
		*/

	}

}
