package test1;


import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Testvalidations {

    WebDriver driver;
    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    @Test(priority = 1)
    public void youtubeTitleTest() {
        driver.get("https://www.youtube.com/");
        Assert.assertTrue(driver.getTitle().contains("YouTube"));
    }

    // Scenario 2: Verify YouTube logo is displayed (Pass)
    @Test(priority = 2)
    public void youtubeLogoTest() {
        WebElement logo = driver.findElement(By.xpath("//yt-icon[@id='logo-icon']"));
        Assert.assertTrue(logo.isDisplayed());
    }

    // Scenario 3: Verify Search works correctly (Pass)
    @Test(priority = 3)
    public void youtubeSearchTest() throws InterruptedException {
        WebElement search = driver.findElement(By.name("search_query"));
        search.clear();
        search.sendKeys("Automation testing");
        driver.findElement(By.id("search-icon-legacy")).click();
        Thread.sleep(3000);
        Assert.assertTrue(driver.getPageSource().contains("Automation"));
    }

    // Scenario 4: Verify YouTube Trending navigation (Pass)
    @Test(priority = 4)
    public void youtubeTrendingTest() {
        driver.get("https://www.youtube.com/feed/trending");
        Assert.assertTrue(driver.getCurrentUrl().contains("trending"));
    }

    // Scenario 5: Verify YouTube Music navigation (Fail – Element not found)
    @Test(priority = 5)
    public void youtubeMusicLinkFailTest() {
        driver.get("https://www.youtube.com/");
        // Intentional wrong locator
        Assert.assertTrue(driver.findElements(By.id("musicLinkInvalid")).size() > 0);
    }

    // Scenario 6: Verify responsiveness (Pass)
    @Test(priority = 6)
    public void youtubeResponsiveTest() {
        driver.manage().window().setSize(new Dimension(800, 600));
        Assert.assertTrue(driver.getTitle().contains("YouTube"));
        driver.manage().window().maximize();
    }

    // Scenario 7: Verify “Shorts” navigation (Pass)
    @Test(priority = 7)
    public void youtubeShortsNavigationTest() {
        driver.get("https://www.youtube.com/shorts");
        Assert.assertTrue(driver.getCurrentUrl().contains("shorts"));
    }

    // Scenario 8: Verify invalid video URL (Fail)
    @Test(priority = 8)
    public void youtubeInvalidVideoTest() {
        driver.get("https://www.youtube.com/watch?v=invalid123");
        Assert.assertTrue(driver.getPageSource().contains("Video unavailable")); // Sometimes false
    }

    // Scenario 9: Verify “About” page navigation (Pass)
    @Test(priority = 9)
    public void youtubeAboutPageTest() {
        driver.get("https://www.youtube.com/about/");
        Assert.assertTrue(driver.getTitle().contains("About"));
    }

    // Scenario 10: Verify homepage refresh functionality (Pass)
    @Test(priority = 10)
    public void youtubeRefreshTest() {
        driver.get("https://www.youtube.com/");
        driver.navigate().refresh();
        Assert.assertTrue(driver.getTitle().contains("YouTube"));
    }

    // ============================================================
    //                🛒 AMAZON TEST SCENARIOS
    // ============================================================

    // Scenario 11: Verify Amazon homepage title (Pass)
    @Test(priority = 11)
    public void amazonTitleTest() {
        driver.get("https://www.amazon.in/");
        Assert.assertTrue(driver.getTitle().contains("Amazon"));
    }

    // Scenario 12: Verify Amazon logo is visible (Pass)
    @Test(priority = 12)
    public void amazonLogoTest() {
        WebElement logo = driver.findElement(By.id("nav-logo-sprites"));
        Assert.assertTrue(logo.isDisplayed());
    }

    // Scenario 13: Verify search functionality (Pass)
    @Test(priority = 13)
    public void amazonSearchTest() throws InterruptedException {
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.clear();
        searchBox.sendKeys("Headphones");
        driver.findElement(By.id("nav-search-submit-button")).click();
        Thread.sleep(3000);
        Assert.assertTrue(driver.getPageSource().contains("Headphones"));
    }

    // Scenario 14: Verify “Today's Deals” page (Pass)
    @Test(priority = 14)
    public void amazonDealsTest() {
        driver.get("https://www.amazon.in/gp/goldbox");
        Assert.assertTrue(driver.getTitle().contains("Deals"));
    }

    // Scenario 15: Verify Cart icon displayed (Pass)
    @Test(priority = 15)
    public void amazonCartIconTest() {
        WebElement cart = driver.findElement(By.id("nav-cart-count"));
        Assert.assertTrue(cart.isDisplayed());
    }

    // Scenario 16: Verify login button redirect (Pass)
    @Test(priority = 16)
    public void amazonLoginRedirectTest() {
        WebElement login = driver.findElement(By.id("nav-link-accountList"));
        login.click();
        Assert.assertTrue(driver.getCurrentUrl().contains("signin"));
    }

    // Scenario 17: Verify invalid product search (Fail – Expecting results)
    @Test(priority = 17)
    public void amazonInvalidProductSearchTest() throws InterruptedException {
        driver.get("https://www.amazon.in/");
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.clear();
        searchBox.sendKeys("xyzabcqwertynoproduct");
        driver.findElement(By.id("nav-search-submit-button")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getPageSource().contains("Results")); // Usually fails
    }

    // Scenario 18: Verify search bar presence (Pass)
    @Test(priority = 18)
    public void amazonSearchBarVisibleTest() {
        driver.get("https://www.amazon.in/");
        Assert.assertTrue(driver.findElement(By.id("twotabsearchtextbox")).isDisplayed());
    }

    // Scenario 19: Verify all category dropdown (Pass)
    @Test(priority = 19)
    public void amazonAllDropdownTest() {
        WebElement dropdown = driver.findElement(By.id("searchDropdownBox"));
        Assert.assertTrue(dropdown.isDisplayed());
    }

    // Scenario 20: Verify help link navigation (Pass)
    @Test(priority = 20)
    public void amazonHelpLinkTest() {
        driver.get("https://www.amazon.in/gp/help/customer/display.html");
        Assert.assertTrue(driver.getTitle().contains("Help"));
    }

    // Scenario 21: Verify Amazon Prime navigation (Pass)
    @Test(priority = 21)
    public void amazonPrimeTest() {
        driver.get("https://www.amazon.in/prime");
        Assert.assertTrue(driver.getCurrentUrl().contains("prime"));
    }

    // Scenario 22: Verify login with blank email (Fail)
    @Test(priority = 22)
    public void amazonBlankLoginFailTest() throws InterruptedException {
        driver.get("https://www.amazon.in/ap/signin");
        WebElement cont = driver.findElement(By.id("continue"));
        cont.click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getPageSource().contains("Enter your email")); // May fail
    }

    // Scenario 23: Verify navigation bar visibility (Pass)
    @Test(priority = 23)
    public void amazonNavBarVisibleTest() {
        Assert.assertTrue(driver.findElement(By.id("nav-main")).isDisplayed());
    }

    // Scenario 24: Verify invalid link (Fail – Wrong URL)
    @Test(priority = 24)
    public void amazonInvalidLinkTest() {
        driver.get("https://www.amazon.in/invalidpage");
        Assert.assertTrue(driver.getTitle().contains("Amazon")); // Will fail with error page
    }

    // Scenario 25: Verify language selection dropdown (Pass)
    @Test(priority = 25)
    public void amazonLanguageDropdownTest() {
        driver.get("https://www.amazon.in/");
        WebElement lang = driver.findElement(By.id("icp-nav-flyout"));
        Assert.assertTrue(lang.isDisplayed());
    }

    // Scenario 26: Verify footer element presence (Pass)
    @Test(priority = 26)
    public void amazonFooterVisibleTest() {
        WebElement footer = driver.findElement(By.id("navFooter"));
        Assert.assertTrue(footer.isDisplayed());
    }

    // Scenario 27: Verify cart count default value (Pass)
    @Test(priority = 27)
    public void amazonCartCountTest() {
        WebElement cartCount = driver.findElement(By.id("nav-cart-count"));
        Assert.assertEquals(cartCount.getText(), "0");
    }

    // Scenario 28: Verify deals page title text (Fail – Title mismatch)
    @Test(priority = 28)
    public void amazonDealsTitleFailTest() {
        driver.get("https://www.amazon.in/gp/goldbox");
        Assert.assertTrue(driver.getTitle().contains("Today's Offers"));
    }

    // Scenario 29: Verify redirect from banner click (Pass)
    @Test(priority = 29)
    public void amazonBannerRedirectTest() {
        driver.get("https://www.amazon.in/");
        WebElement banner = driver.findElement(By.cssSelector("a[href*='/gp/browse']"));
        banner.click();
        Assert.assertTrue(driver.getCurrentUrl().contains("gp"));
    }

    // Scenario 30: Verify invalid locator for logo (Fail)
    @Test(priority = 30)
    public void amazonLogoInvalidFailTest() {
        Assert.assertTrue(driver.findElements(By.id("fake-logo")).size() > 0);
    }

    // ============================================================
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}