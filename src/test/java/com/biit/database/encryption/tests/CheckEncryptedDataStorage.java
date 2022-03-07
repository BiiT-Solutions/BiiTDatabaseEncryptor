package com.biit.database.encryption.tests;

import com.biit.database.encryption.TestEntity;
import com.biit.database.encryption.TestEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.testng.AbstractTransactionalTestNGSpringContextTests;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@SpringBootTest
@Test(groups = "encryptedData")
public class CheckEncryptedDataStorage extends AbstractTransactionalTestNGSpringContextTests {
    private static final int NUMBER_OF_ENTITIES = 100;

    private Set<TestEntity> entities = new HashSet<>();

    @Autowired
    private TestEntityRepository testEntityRepository;


    public Set<TestEntity> createEntities() {
        Set<TestEntity> entities = new HashSet<>();
        for (int i = 0; i < NUMBER_OF_ENTITIES; i++) {
            TestEntity randomEntity = new TestEntity();
            randomEntity.setData();
            entities.add(randomEntity);
        }
        return entities;
    }

    @Test
    public void storeAndCheck() {
        Set<TestEntity> originalEntities = createEntities();
        entities = new HashSet<>(testEntityRepository.saveAll(createEntities()));
        Assert.assertEquals(originalEntities, new HashSet<>(testEntityRepository.findAll()));

    }
}
