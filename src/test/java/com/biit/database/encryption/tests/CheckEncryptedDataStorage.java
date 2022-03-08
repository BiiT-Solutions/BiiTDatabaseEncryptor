package com.biit.database.encryption.tests;

import com.biit.database.encryption.TestEntity;
import com.biit.database.encryption.TestEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.testng.AbstractTransactionalTestNGSpringContextTests;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.Set;

@SpringBootTest
@Test(groups = "encryptedData")
public class CheckEncryptedDataStorage extends AbstractTransactionalTestNGSpringContextTests {
    private static final int NUMBER_OF_ENTITIES = 1000;

    private Set<TestEntity> entities = new HashSet<>();

    @Autowired
    private TestEntityRepository testEntityRepository;


    public Set<TestEntity> createEntities() {
        Set<TestEntity> entities = new HashSet<>();
        for (int i = 0; i < NUMBER_OF_ENTITIES; i++) {
            entities.add(TestEntity.newEntity());
        }
        return entities;
    }

    @Test
    public void storeAndCheck() {
        Set<TestEntity> originalEntities = createEntities();
        entities = new HashSet<>(testEntityRepository.saveAll(originalEntities));
        Assert.assertEquals(testEntityRepository.count(), NUMBER_OF_ENTITIES);
        Assert.assertEquals(new HashSet<>(entities), originalEntities);
        Assert.assertEquals(new HashSet<>(testEntityRepository.findAll()), entities);

    }
}
