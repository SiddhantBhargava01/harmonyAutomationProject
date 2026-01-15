package tests;

import org.testng.annotations.Test;
import BaseTest.BaseTest;

public class HomeTest extends BaseTest {

    @Test
    public void openApplicationTest() {

        // Browser aur URL already BaseTest ke @BeforeMethod mein open ho chuka hai
        // Agar yahan aaye ho, matlab application successfully open hui hai

        System.out.println("Application opened successfully");
    }
}
