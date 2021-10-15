package com.biit.database.encryption.tests;

import com.biit.database.encryption.KeyProperty;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.testng.AbstractTestNGSpringContextTests;
import org.testng.Assert;
import org.testng.annotations.Test;

@SpringBootTest
@Test(groups = "keyProperties")
public class KeyPropertyTest extends AbstractTestNGSpringContextTests {

    @Test
    public void checkKeyProperty() {
        Assert.assertEquals(KeyProperty.databaseEncryptionKey, "asd123");
    }

}
