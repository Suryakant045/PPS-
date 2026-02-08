package kalighatastores;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class TestKGProduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(5));
		driver.manage().window().maximize();

		driver.get("https://kalighatastores.com/green-hand-embellished-gown-kgtc102246");
		WebElement eleshortDes = driver.findElement(By.xpath("//h4[@itemprop='name']"));
		String shortDes = eleshortDes.getText();
		System.out.println(shortDes);
		System.out.println();

		WebElement eleDes = driver.findElement(By.cssSelector("p[class='h6 cl-dark-gray'] p"));
		String fullDes = eleDes.getText();
		System.out.println(fullDes);
		System.out.println();

		WebElement eleprice = driver.findElement(By.xpath("//div[@class='row cl-mine-shaft']"));
		String price = eleprice.getText();
		System.out.println(price + "\n");
		/*
		WebElement eleprice = driver.findElement(By.xpath("//div[@class='flex middle-xs price']/span[2]"));
		String Price = eleprice.getText();
		System.out.println("Product price = " + Price + "\n");

		WebElement eledisprice = driver.findElement(By.xpath("//div[@class='flex middle-xs price']/span[1]"));
		String DiscountedPrice = eledisprice.getText();
		System.out.println("Discounted Product price = " + DiscountedPrice + "\n");

		WebElement eledecount = driver.findElement(By.xpath("//div[@class='flex middle-xs price']/span[3]"));
		String Disocunt = eledecount.getText();
		System.out.println("Disocunt = " + Disocunt + "\n");
	*/

		List<WebElement> elesize = driver.findElements(By.xpath("//div[@class='flex-1']/button"));
		elesize.size();
		for (int i = 0; i < elesize.size(); i++) {
			WebElement sizeName = elesize.get(i);
			if (sizeName.isEnabled()) {
				String sizeText = sizeName.getText();
				System.out.print(sizeText + " ");
			}

		}

	}

}
